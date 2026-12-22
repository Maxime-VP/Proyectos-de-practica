class LogicalOperators {

    // &&, ||, and ! (AND, OR, NOT) are logical operators in Java used to combine or negate boolean expressions.

    public static void main(String[] args) {
        int a = 10;
        int b = 20;

        // Logical AND (&&)
        if (a > 5 && b > 15) {
            System.out.println("Both conditions are true.");
        }

        // Logical OR (||)
        if (a < 5 || b > 15) {
            System.out.println("At least one condition is true.");
        }

        // Logical NOT (!)
        boolean isTrue = false;
        if (!isTrue) {
            System.out.println("The condition is false.");
        }
    }


}