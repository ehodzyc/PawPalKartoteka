package pawpal;

import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoCursor;
import com.mongodb.client.MongoDatabase;
import org.bson.Document;
import org.bson.types.ObjectId;
import com.mongodb.client.model.Filters;
import java.util.ArrayList;
import com.mongodb.client.model.Updates;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.nio.file.StandardOpenOption;


public class DogManager {

    private final MongoCollection<Document> collection;

    public DogManager() {
        MongoDatabase db = MongoDBConnection.getDatabase();
        collection = db.getCollection("dogs");

        if (!db.listCollectionNames()
                .into(new ArrayList<String>()).contains("dogs")) {

            addDog(new Dog("Rex", 3, "Mješanac",
                    "U skloništu", "Srednji"));

            addDog(new Dog("Luna", 2, "Labrador",
                    "U skloništu", "Veliki"));

            addDog(new Dog("Boris", 7, "Mješanac",
                    "U skloništu", "Mali"));

            addDog(new Dog("Zara", 1, "Husky",
                    "U skloništu", "Veliki"));
        }
    }

    public void addDog(Dog dog) {
        collection.insertOne(dog.toDocument());

        logActivity("Upisan pas: " + dog.getName());
    }

    public ArrayList<Dog> getAllDogs() {

        ArrayList<Dog> list = new ArrayList<>();

        MongoCursor<Document> cursor =
                collection.find().iterator();

        while (cursor.hasNext()) {

            Document d = cursor.next();

            Dog dog = new Dog(
                    d.getString("name"),
                    d.getInteger("age"),
                    d.getString("breed"),
                    d.getString("status"),
                    d.getString("size")
            );

            dog.setId(d.getObjectId("_id"));

            list.add(dog);
        }

        cursor.close();
        return list;
    }

    public void updateDog(ObjectId id, Dog dog) {
        collection.replaceOne(
                Filters.eq("_id", id),
                dog.toDocument()
        );

        logActivity("Azuriran pas: " + dog.getName()
                + " | ID: " + id);
    }
    public void deleteDog(ObjectId id) {
        collection.deleteOne(
                Filters.eq("_id", id)
        );

        logActivity("Izbrisan pas | ID: " + id);
    }
    public void adoptDog(ObjectId id) {
        collection.updateOne(
                Filters.eq("_id", id),
                Updates.set("status", "Udomljen")
        );

        logActivity("Udomljen pas | ID: " + id);
    }

    public void exportReport() throws IOException {

        ArrayList<Dog> list = getAllDogs();

        int shelter = 0;
        int adopted = 0;
        int treatment = 0;

        int small = 0;
        int medium = 0;
        int large = 0;

        for (Dog dog : list) {

            if (dog.getStatus().equals("U skloništu")) {
                shelter++;
            } else if (dog.getStatus().equals("Udomljen")) {
                adopted++;
            } else if (dog.getStatus().equals("Na liječenju")) {
                treatment++;
            }

            if (dog.getSize().equals("Mali")) {
                small++;
            } else if (dog.getSize().equals("Srednji")) {
                medium++;
            } else if (dog.getSize().equals("Veliki")) {
                large++;
            }
        }

        String report = "Ukupno pasa: " + list.size() + "\n"
                + "U skloništu: " + shelter + "\n"
                + "Udomljeni: " + adopted + "\n"
                + "Na liječenju: " + treatment + "\n\n"
                + "Po veličini:\n"
                + "Mali: " + small + "\n"
                + "Srednji: " + medium + "\n"
                + "Veliki: " + large + "\n\n"
                + "Kartoteka pasa:\n";

        for (Dog dog : list) {
            report += dog.getName() + " | "
                    + dog.getAge() + " | "
                    + dog.getBreed() + " | "
                    + dog.getStatus() + " | "
                    + dog.getSize() + "\n";
        }

        Files.writeString(Path.of("izvjestaj.txt"), report);
    }
    private void logActivity(String action) {
        try {
            String time = LocalDateTime.now().format(
                    DateTimeFormatter.ofPattern("dd.MM.yyyy HH:mm:ss")
            );

            Files.writeString(
                    Path.of("aktivnosti.log"),
                    time + " - " + action + "\n",
                    StandardOpenOption.CREATE,
                    StandardOpenOption.APPEND
            );

        } catch (IOException ex) {
            System.out.println("Greska pri pisanju loga!");
        }
    }
}