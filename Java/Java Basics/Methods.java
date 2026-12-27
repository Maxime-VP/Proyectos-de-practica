class Methods {

    // los methods son esencialmente funciones. Sirven para realizar tareas especificas
    // pueden recibir parámetros y devolver valores. Si no devuelven valores, se les llama void methods.

    // Los métodos pueden ser llamados desde otros métodos, incluyendo el método main.

    public static void main(String[] args) {
        int result = add(5, 10);
        System.out.println("The sum is: " + result);

        printHappyBirthday();
        printHappyBirthdayWithName("Alice");
        printHappyBirthdayWithNameAndAge("Bob", 25);
    }

    static int add(int a, int b) {
        return a + b;
    }

    static void printHappyBirthday() {
        System.out.println("Happy Birthday!");
    }

    static void printHappyBirthdayWithName(String name) {
        System.out.println("Happy Birthday, " + name + "!");
    }

    static void printHappyBirthdayWithNameAndAge(String name, int age) {
        System.out.println("Happy Birthday, " + name + "! You are " + age + ".");
    }
}