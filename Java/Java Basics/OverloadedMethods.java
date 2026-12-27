class OverloadedMethods {

    // Overloaded methods are methods that have the same name but different parameter lists 
    // (different number of parameters or different types of parameters). 
    // This allows for different implementations based on the input provided.

    // Method with two integer parameters
    public int add(int a, int b) {
        return a + b;
    }

    // Overloaded method with three integer parameters
    public int add(int a, int b, int c) {
        return a + b + c;
    }

    // Overloaded method with two double parameters
    public double add(double a, double b) {
        return a + b;
    }

    // Overloaded method with two string parameters
    public String add(String a, String b) {
        return a + b;
    }

    public static void main(String[] args) {
        OverloadedMethods om = new OverloadedMethods();

        System.out.println("Sum of 2 and 3: " + om.add(2, 3)); // Calls the first method
        System.out.println("Sum of 1, 2 and 3: " + om.add(1, 2, 3)); // Calls the second method
        System.out.println("Sum of 2.5 and 3.5: " + om.add(2.5, 3.5)); // Calls the third method
        System.out.println("Concatenation of 'Hello' and 'World': " + om.add("Hello", "World")); // Calls the fourth method
    }
}