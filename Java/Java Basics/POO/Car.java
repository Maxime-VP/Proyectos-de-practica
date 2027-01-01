class Car {
    private String make; // este private evita que se pueda acceder directamente a la variable desde fuera de la clase, 
    // protegiendo los datos y asegurando que solo se pueda acceder a ellos a través de los métodos getter y setter.
    
    private String model;
    private int year;

    // Getter for make
    public String getMake() {
        return make;
    }

    // Setter for make
    public void setMake(String make) {
        this.make = make;
    }

    // Getter for model
    public String getModel() {
        return model;
    }

    // Setter for model
    public void setModel(String model) {
        this.model = model;
    }

    // Getter for year
    public int getYear() {
        return year;
    }

    // Setter for year
    public void setYear(int year) {
        this.year = year;
    }
}