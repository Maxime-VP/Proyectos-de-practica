class Car {

    String model;
    int year;
    Engine engine; // Composición: La clase Car tiene un objeto Engine como parte de su estado.

    Car(String model, int year, String engine) {
        this.model = model;
        this.year = year;
        this.engine = new Engine(engine);
    }

    String getCarInfo() {
        return "Model: " + this.model + ", Year: " + this.year + ", Engine Type: " + this.engine.getEngineType();
    }
}