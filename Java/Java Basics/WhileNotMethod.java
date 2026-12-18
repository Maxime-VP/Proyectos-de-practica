import java.util.Scanner;
public class WhileNotMethod {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            
            String email = "", domain, username;

            while (!email.contains("@")) {
                System.out.print("Enter your email: ");
                email = scanner.nextLine();
                
                if (!email.contains("@")) {
                    System.out.println("Invalid email. Please try again.");
                }
            }   
            
            domain = email.substring(email.indexOf('@') + 1);
            username = email.substring(0, email.indexOf('@'));

            System.out.println("Username: " + username);
            System.out.println("Domain: " + domain);
        }
    }
}