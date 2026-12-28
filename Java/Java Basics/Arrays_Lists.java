import java.util.Arrays;
import java.util.Scanner;

class Arrays_Lists {

    public static void main(String[] args) {
        
        String[] fruits = {"banana", "pear", "apple", "coconut"};
        
        //Los arrays son listas, si se imprime directamente la lista nos dara el address en lugar de los valores
        
        System.out.println("El address es " + fruits);

        // Para acceder a las listas usamos indices dentro de [], el primer elemento es el 0
        System.out.println("This fruit is a " + fruits[1]);

        printList(fruits);
        System.out.println();

        // Array.sort() es un void, no regresa la lista ordenada, la ordena en el address original

        Arrays.sort(fruits);
        printList(fruits);
        System.out.println();

        // En java a las listas no se les puede agregar elementos como en python
        // En Java se asignan estos elementos y la lista debe tener espacio suficiente

        System.out.println("-------------------------");
         // Lista con 3 espacios

        Scanner scanner = new Scanner(System.in);
        
        System.out.println("Cuantos elementos van en la lista?");
        int desirdListLenght = scanner.nextInt();
        scanner.nextLine(); // Consume el salto de linea del nextInt

        String[] listaX = new String[desirdListLenght]; // Se le debe de decir que tan larga debe de ser


        for (int i=0;i<listaX.length;i++){
            System.out.println("Enter an item: ");
            listaX[i]= scanner.nextLine();
        }
        scanner.close();

        printList(listaX);


    }

    static void printList(String[] lista) {

            int numOfItems = lista.length;

            System.out.println("There are " + numOfItems + " items");

            for (int i =0; i<numOfItems; i++) {
            if (i == numOfItems-1){
                System.out.print(lista[i]);
                
            } else {
                System.out.print(lista[i] + ", ");
            }
            }
            System.out.println("");   
    }
}
