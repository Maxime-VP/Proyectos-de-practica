class ArrayOfCars {
    public static void main(String[] args) {
        Car car1 = new Car("Mustang", "red");
        Car car2 = new Car("Viper", "blue");
        Car car3 = new Car("Toyota", "pink");

        Car[] cars = {car1, car2, car3};

        Car[] cars2 = {new Car("Mustang2", "red"), new Car("Viper2", "blue"), new Car("Toyota2", "pink")}; //objetos anonimos (no tienen nombre de variable)

        driveAllCars(cars);
        driveAllCars(cars2);

    }
    static void driveAllCars(Car[] carList){
            for (Car car : carList){
                car.drive();
            }
    }
}