class ternaryOperations {
    public static void main(String[] args) {

        // ternary operator is a shorthand for if-else statement
        // variable = (condition) ? expressionIfTrue : expressionIfFalse;

        int a = 10;
        int b = 20;

        // Using ternary operator to find the maximum of two numbers
        int max = (a > b) ? a : b;

        System.out.println("The maximum value is: " + max);

        // Using ternary operator to check for a passing grade.

        double grade = 60;
        String result = (grade >= 60) ? "Pass" : "Fail";
        System.out.println("The result is: " + result);

    }
}