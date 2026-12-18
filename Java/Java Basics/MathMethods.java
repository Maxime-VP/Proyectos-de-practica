class MathMethods {

    /*
        Math.pow(base, exponent)
        Math.round(value)
        Math.ceil(value)
        Math.floor(value)
        Math.max(a, b)
        Math.min(a, b)
        Math.abs(value)
        Math.sqrt(value)
        Math.PI Constant for the value of π
        Math.E Constant for the value of e
    */


    public static void main(String[] args) {
        // Example usage of Math methods
        double number = -5.7;

        // Absolute value
        double absoluteValue = Math.abs(number);
        System.out.println("Absolute value of " + number + " is: " + absoluteValue);

        // Square root
        double squareRoot = Math.sqrt(25);
        System.out.println("Square root of 25 is: " + squareRoot);

        // Power
        double power = Math.pow(2, 3);
        System.out.println("2 raised to the power of 3 is: " + power);

        // Rounding
        double roundedValue = Math.round(4.6);
        System.out.println("Rounded value of 4.6 is: " + roundedValue);

        // Maximum and Minimum
        int max = Math.max(10, 20);
        int min = Math.min(10, 20);
        System.out.println("Maximum of 10 and 20 is: " + max);
        System.out.println("Minimum of 10 and 20 is: " + min);
    }
}