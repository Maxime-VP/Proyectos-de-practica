/*
scanner es una clase en Java que se utiliza para leer la entrada del usuario desde diferentes fuentes, como la consola, archivos o cadenas de texto.

ES IMPORTANTE: CERRAR EL OBJETO SCANNER DESPUES DE USARLO PARA LIBERAR RECURSOS. Esto se puede hacer utilizando el método close() del objeto Scanner

Para usar la clase Scanner, primero debes importarla desde el paquete java.util. Luego, puedes crear un objeto Scanner y utilizar sus métodos para leer diferentes tipos de datos, como enteros, cadenas de texto, números decimales, etc.
Algunos métodos comunes de la clase Scanner son:
- nextLine(): lee una línea completa de entrada del usuario.
- next(): lee la siguiente palabra de entrada del usuario.
- nextInt(): lee un número entero de entrada del usuario.
- nextDouble(): lee un número decimal de entrada del usuario.

*/

import java.util.Scanner;

public class ScannerImp {
    public static void main(String[] args) {
        
        try (java.util.Scanner scanner = new java.util.Scanner(System.in)) {

            System.out.print("Ingrese su nombre: ");
            String nombre = scanner.nextLine();  //scanner.nextLine() lee una línea completa de entrada del usuario
            //String nombre = scanner.next();  //scanner.next() lee la siguiente palabra de entrada

            System.out.print("Ingrese su edad: ");
            int edad = scanner.nextInt();  //scanner.nextInt() lee un número entero de entrada del usuario

            System.out.println("Hola " + nombre + ", \ntienes " + edad + " anios.");
            // !!!Cierra el objeto Scanner para liberar recursos!!!
        }
        catch (Exception e) {
            System.out.println("Error al leer la entrada: " + e.getMessage());
        }
    }
}