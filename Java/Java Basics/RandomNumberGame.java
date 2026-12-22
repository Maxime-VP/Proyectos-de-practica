import java.util.Random;
import java.util.Scanner;

class RandomNumberGame {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int numberToGuess = new Random().nextInt(100) + 1;
        int userGuess;
        int attempts = 0;

        System.out.println("Welcome to the Random Number Guessing Game!");
        System.out.println("I have selected a random number between 1 and 100.");
        System.out.println("Try to guess the number!");

        do {
            System.out.print("Enter your guess: ");
            userGuess = scanner.nextInt();
            attempts++;

            if (userGuess < numberToGuess) {
                System.out.println("Too low! Try again.");
            } else if (userGuess > numberToGuess) {
                System.out.println("Too high! Try again.");
            } else {
                System.out.println("Congratulations! You've guessed the number " + numberToGuess + " in " + attempts + " attempts.");
            }
        } while (userGuess != numberToGuess);

        scanner.close(); // Close the Scanner object
    }
}