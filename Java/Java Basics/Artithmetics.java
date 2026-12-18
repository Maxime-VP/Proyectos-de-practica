// Las operaciones aritméticas básicas en Java incluyen suma, resta, multiplicación, división y módulo. 

// Las operaciones siguen PEMDAS (Paréntesis, Exponentes, Multiplicación y División, Suma y Resta) 

class Arithmetics {
    public static void main(String[] args) {
        int a = 10;
        int b = 5;

        // Suma
        int sum = a + b;
        System.out.println("Suma: " + sum);

        // Resta
        int difference = a - b;
        System.out.println("Resta: " + difference);

        // Multiplicación
        int product = a * b;
        System.out.println("Multiplicación: " + product);

        // División
        int quotient = a / b;
        System.out.println("División: " + quotient);

        // Módulo
        int remainder = a % b;
        System.out.println("Módulo: " + remainder);

        // Incremento (aumenta en 1)
        a++;
        System.out.println("Incremento: " + a);

        // Decremento (disminuye en 1)
        a = 11; // Reset a to 11 for demonstration
        a--;
        System.out.println("Decremento: " + a);

        // Augmentacion, como el operador lleva el signo de asignacion, el resultado se guarda en la variable a
        a = 10; // Reset a to 10 for demonstration
        a += b;
        System.out.println("Augmentacion por suma: " + a);

        a = 10; // Reset a to 10 for demonstration
        a -= b;
        System.out.println("Augmentacion por resta: " + a);

        a = 10; // Reset a to 10 for demonstration
        a *= b;
        System.out.println("Augmentacion por multiplicacion: " + a);

        a = 10; // Reset a to 10 for demonstration
        a /= b;
        System.out.println("Augmentacion por division: " + a);
    }
}