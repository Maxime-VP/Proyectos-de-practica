import java.util.Random;
import java.util.Scanner;


class DiceThrower {

    static void main(String[] args) {

        Random random = new Random();
        Scanner scanner = new Scanner(System.in);

        // Java Dice roller
        // Get # of dice
        // Check if # of dice is positive
        int numberOfDice;
        do {
            System.out.println("Enter how many dice to roll");
            numberOfDice = scanner.nextInt();
            if (numberOfDice <=0){
                System.out.println("Enter a positive number");
            }
        } while (numberOfDice <= 0);
        
        int total = 0;
        int rolledNum;

        // Roll all the dice
        for (int i = 0; i< numberOfDice; i++){
            
            rolledNum = random.nextInt(1,7);
    
            printDie(rolledNum);
            total += rolledNum;

        }
        // Get the total

        System.out.println("El total es " + total);
        
        // Display ascii of dice
        scanner.close();
    }

    
    static void printDie(int rolledNum) {

        String dice1 = """
                 -------
                |       |
                |   O   |
                |       |
                 -------
                """;

        String dice2 = """
                 -------
                | O     |
                |       |
                |     O |
                 -------
                """;

        String dice3 = """
                 -------
                | O     |
                |   O   |
                |     O |
                 -------
                """;

        String dice4 = """
                 -------
                | O   O |
                |       |
                | O   O |
                 -------
                """;

        String dice5 = """
                 -------
                | O   O |
                |   O   |
                | O   O |
                 -------
                """;

        String dice6 = """
                 -------
                | O   O |
                |  O O  | 
                | O   O |
                 -------
                """;

        switch (rolledNum) {
            case 1 -> System.out.println(dice1);
            case 2 -> System.out.println(dice2);
            case 3 -> System.out.println(dice3);
            case 4 -> System.out.println(dice4);
            case 5 -> System.out.println(dice5);
            case 6 -> System.out.println(dice6);
        }
    }

}