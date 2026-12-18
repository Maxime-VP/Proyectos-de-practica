import java.util.Scanner;

/* 
Some methods that can be used in if statements are:
- isEmpty() - checks if a string is empty
if(name.isEmpty()) {}
- equals() - checks if two strings are equal
if(name.equals("John")) {}
- contains() - checks if a string contains a specific sequence of characters
if(name.contains("oh")) {}
- length() - returns the length of a string
if(name.length() > 5) {}
- toLowerCase() - converts a string to lowercase
if(name.toLowerCase().equals("john")) {}
- toUpperCase() - converts a string to uppercase
if(name.toUpperCase().equals("JOHN")) {}
- trim() - removes leading and trailing whitespace from a string
if(name.trim().equals("John")) {}

*/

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
/*
Other methods that can be used in if statements are (there are many more):
- isDigit() - checks if a character is a digit
- isLetter() - checks if a character is a letter
- isWhitespace() - checks if a character is a whitespace
- isUpperCase() - checks if a character is uppercase
- isLowerCase() - checks if a character is lowercase
- isLetterOrDigit() - checks if a character is a letter or digit
- isDefined() - checks if a character is defined in Unicode
- isIdentifierIgnorable() - checks if a character is ignorable in an identifier
*/