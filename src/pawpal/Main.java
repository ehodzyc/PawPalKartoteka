package pawpal;

import org.bson.Document;

public class Main {

    public static void main(String[] args) {

        MongoDBConnection.getDatabase()
                .runCommand(new Document("ping", 1));

        System.out.println("Konekcija sa MongoDB uspjesna!");
    }
}
