class Triangle extends Shape{

    double width;
    double height;


    public Triangle(double width, double height) {
        this.width = width;
        this.height = height;
    }

    @Override
    double area() {
        return this.width*this.height/2;
    }

}