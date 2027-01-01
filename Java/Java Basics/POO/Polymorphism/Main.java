class Main {
    public static void main(String[] args) {

        Car myCar = new Car();
        Bike myBike = new Bike();
        Boat myBoat = new Boat();

        myCar.go();   // Output: The car is driving.
        myBike.go();  // Output: The bike is pedaling.
        myBoat.go();  // Output: The boat is sailing.

        // Bike[] bikes = {myBike, myBoat}; esto esta mal porque myBoat no es un Bike, es un Boat.

        // Sin embargo, podemos crear un arreglo de Vehicle y almacenar diferentes tipos de vehículos en él:
        Vehicle[] vehicles = {myCar, myBike, myBoat};

        for (Vehicle vehicle : vehicles) {
            vehicle.go(); // Output: The car is driving. The bike is pedaling. The boat is sailing.
        }

        Vehicle vehicle1;
        int option = 1; // This could be set based on some condition or user input
        if (option == 1) {
            vehicle1 = new Car();
        } else if (option == 2) {
            vehicle1 = new Bike();
        } else {
            vehicle1 = new Boat();
        }
        vehicle1.go(); // Output: The car is driving.

    }
}