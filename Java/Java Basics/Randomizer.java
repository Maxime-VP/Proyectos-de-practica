import java.util.Random;

class Randomizer {

    public static void main(String[] args) {

        Random random = new Random();

        int randomNumber = random.nextInt(1,7); // Generates a random number between 1 and 6
        System.out.println("Random number: " + randomNumber);

        double randomDouble = random.nextDouble(); // Generates a random double between 0.0 and 1.0
        System.out.println("Random double: " + randomDouble);

        boolean randomBoolean = random.nextBoolean(); // Generates a random boolean value
        System.out.println("Random boolean: " + randomBoolean);
    }
}