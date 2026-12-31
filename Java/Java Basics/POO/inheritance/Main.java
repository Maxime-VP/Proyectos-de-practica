public class Main{
    public static void main(String[] args){
        Dog dog = new Dog();
        Cat cat = new Cat();

        System.out.println(cat.isAlive);
        System.out.println(dog.isAlive);

        cat.eat();
        dog.eat();

        cat.speak(); // Esta clase toma la funcion de la clase padre porque no tiene su propia funcion
        dog.speak(); // Esta clase si tiene su propio metodo speak definido por lo que hace algo distinto
    }
}