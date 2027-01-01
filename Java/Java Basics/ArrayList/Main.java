import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        // ArrayList = A resizable array, which can be found in the java.util package.
        ArrayList<String> list = new ArrayList<>(); //Java infiere el tipo del segundo <> por el tipo del primero, por lo que no es necesario repetirlo.
    
        list.add("Hello");
        list.add("World");
        list.add("!");

        System.out.println(list); // Output: [Hello, World, !]


        ArrayList<Integer> list2 = new ArrayList<>(); //Java infiere el tipo del segundo <> por el tipo del primero, por lo que no es necesario repetirlo.
    
        list2.add(10);
        list2.add(20);
        list2.add(30);

        System.out.println(list2); // Output: [10, 20, 30]

        list2.remove(1); // Remove the element at index 1 (20)
        System.out.println(list2); // Output: [10, 30]

        list2.remove(Integer.valueOf(30)); // Remove the element with value 30

        list2.add(40);
        list2.add(50);

        list2.set(1, 60); // Set the element at index 1 to 60
        System.out.println(list2); // Output: [10, 60, 50]

        System.out.println(list2.get(1)); // Output: 60

        System.out.println(list2.size()); // Output: 3
    

        // Para ordenar array imortamos la clase Collections y usamos el método sort() para ordenar el array.
        list2.add(1);
        System.out.println(list2); // Output: [10, 60, 50, 1]

        java.util.Collections.sort(list2); // Sort the ArrayList in ascending order
        System.out.println(list2); // Output: [1, 10, 50, 60]
    }
}