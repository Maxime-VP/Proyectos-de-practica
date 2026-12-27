public class LocalAndClass {

    static int x = 3; //CLASS VARIABLE esta variable esta fuera de las funciones por lo que puede ser encontrada por fuera.
    // Las CLASS VARIABLES son utiles para constantes, pero usualmente es mejor usar variables locales

    public static void main(String[] args) {
        
        int localVariable = 10; // This is a local variable, only accessible within the main method
        System.out.println("Local variable: " + localVariable);
        doSomething(); // Calling another method to demonstrate local variable scope

        printX();
        printNewX();

    }

    static void doSomething() {
        int localVariable = 20; // This is another local variable, only accessible within the doSomething method
        System.out.println("Another local variable inside another function (method): " + localVariable);
    }

    static void printX() {
        System.out.println(x);
    }

    static void printNewX(){
        int x = 7;
        System.err.println(x);
    }
}