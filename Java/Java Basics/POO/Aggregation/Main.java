class Main {
    public static void main(String[] args) {
        //Agregation -> Es una relación entre clases donde una clase contiene a otra clase como parte de su estado. 
        // La clase que contiene a la otra clase se llama "agregadora" y la clase contenida se llama "agregada". 
        // La agregación es una relación "tiene un" (has-a) entre clases. 
        // La agregación es una relación más débil que la composición, ya que la agregada puede existir independientemente de la agregadora.


        Book book1 = new Book("The Great Gatsby", 180);
        Book book2 = new Book("To Kill a Mockingbird", 281);
        Book book3 = new Book("1984", 328);

        Library library = new Library("My Library", 1998, new Book[]{book1, book2, book3});

        System.out.println(library.books[2].displayInfo()); // Output: Title: 1984, Pages: 328
        
    }
}