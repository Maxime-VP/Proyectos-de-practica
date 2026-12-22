import java.util.Scanner;

class WhileLoops {
    public static void main(String[] args) {
        // While loops are used to execute a block of code repeatedly as long as a specified condition is true.
        // The loop will continue until the condition becomes false.

        int count = 1; // Initialize a counter variable

        while (count <= 5) { // Condition to check
            System.out.println("Count is: " + count); // Print the current value of count
            count++; // Increment the counter variable
        }
        Scanner scanner = new Scanner(System.in); // Create a Scanner object to read input from the console
        String name = "";
        while (name.trim().isEmpty()) { // Check if the name is empty
            System.out.println("Please enter your name: ");
            name = scanner.nextLine();
        }

        System.out.println("Hello, " + name + "!"); // Greet the user with their name

        scanner.close(); // Close the Scanner object
    }
}