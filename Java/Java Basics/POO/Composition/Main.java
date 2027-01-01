public class Main {
    public static void main(String[] args) {

        // El engine es parte del coche por lo que no se puede crear un engine sin un coche, por lo que es una relación de composición

        Car car = new Car("Toyota", 2020, "V6");

        System.out.println(car.getCarInfo());

        System.out.println("Motor: " + car.engine.type); // Esto se puede porque no es private,
        // pero no es recomendable acceder a atributos de otra clase directamente, se recomienda usar getters y setters

    }
}