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

        if (a > 5 && b < 15 && a < b   ) {
            System.out.println("This will not print because the second condition is false.");
        } else {
            System.out.println("At least one of the conditions is false.");
        }

        if (a > 5 || (b < 15 && a < b)) {
            System.out.println("This will print because at least one condition is true.");
        } else {
            System.out.println("All conditions are false.");
        }

        if ((a > 5 || b < 15) && a < b) {
            System.out.println("This will print because at least one condition on the left side is true and the right side condition is also trueS.");
        } else {
            System.out.println("All conditions are false.");
        }

        if ((a > 5 || b < 15) && a > b) {
            System.out.println("This will not print because the right side condition is false.");
        } else {
            System.out.println("Both conditions on the left are false or the right side condition is false.");
        }
    }


}