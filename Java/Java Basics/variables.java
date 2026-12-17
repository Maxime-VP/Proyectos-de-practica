/*
En java hay varios tipos de variables:
- Primitivas: simple value stored directly in memory (int, float, double, char, boolean, byte, short, long)
- Referenciadas: memory address (stack) that points to the (heap) actual object in memory (String, Arrays, Objetos)
*/

/*
Para crear uma variable hacemos 2 pasos:
1. Declarar la variable: tipo nombreVariable;
2. Asignacion: nombreVariable = valor;
*/

class main {
    public static void main(String[] args) {
        //Declaracion y asignacion en una sola linea
        int number = 10;
        System.out.println("int: " + number);

        double decimal = 10.5;
        System.out.println("double: " + decimal);

        float floatNumber = 10.5f;
        System.out.println("float: " + floatNumber);

        char character = 'A';
        System.out.println("char: " + character);

        boolean isTrue = true;
        System.out.println("boolean: " + isTrue);

        String text = "Hola mundo";
        System.out.println("String: " + text);
    }
}


