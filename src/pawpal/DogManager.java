package pawpal;

import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoCursor;
import com.mongodb.client.MongoDatabase;
import org.bson.Document;
import org.bson.types.ObjectId;
import com.mongodb.client.model.Filters;
import java.util.ArrayList;
import com.mongodb.client.model.Updates;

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
    }
    public void deleteDog(ObjectId id) {
        collection.deleteOne(
                Filters.eq("_id", id)
        );
    }
    public void adoptDog(ObjectId id) {
        collection.updateOne(
                Filters.eq("_id", id),
                Updates.set("status", "Udomljen")
        );
    }
}