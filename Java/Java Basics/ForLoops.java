class ForLoops {
    public static void main(String[] args) {
        // Example of a for loop
        for (int i = 0; i < 5; i++) {
            System.out.println("Iteration: " + i);
        }

        for (int i = 5; i > 0; i--) {

            if (i == 3) {
                System.out.println("Skipping iteration: " + i);
                continue; // Skip the rest of the loop body for this iteration
            }

            if (i == 1) {
                System.out.println("Breaking the loop at iteration: " + i);
                break; // Exit the loop entirely
            }
            System.out.println("Countdown: " + i);
        }


        // Nested for loop example
        for (int i = 1; i <= 3; i++) {
            for (int j = 1; j <= 3; j++) {
                System.out.println("i: " + i + ", j: " + j);
            }
        }
    }
}