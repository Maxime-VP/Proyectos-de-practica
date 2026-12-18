import java.util.Scanner;

class IfStatement {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter your age:");
        while (!scanner.hasNextInt()) {
            System.out.println("Please enter a valid integer for age.");
            scanner.next();
        }
        int age = scanner.nextInt();

        if (age == 18) {
            System.out.println("You are eligible to vote... Barely!");
        } else if (age > 18) {
            System.out.println("You are eligible to vote.");
        } else if (age < 0) {
            System.out.println("You think you are funny");
        } else {
            System.out.println("You are not eligible to vote.");
        }


        scanner.close();
    }
}