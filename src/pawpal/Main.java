package pawpal;

public class Main {

    public static void main(String[] args) {

        DogManager manager = new DogManager();

        for (Dog dog : manager.getAllDogs()) {

            System.out.println("Ime: " + dog.getName());
            System.out.println("Dob: " + dog.getAge());
            System.out.println("Pasmina: " + dog.getBreed());
            System.out.println("Status: " + dog.getStatus());
            System.out.println("Velicina: " + dog.getSize());

            System.out.println("--------------------");
        }
    }
}
