class Square extends Shape {

    double lado;

    

    public Square(double lado) {
        this.lado = lado;
    }

    @Override
    double area(){
        return this.lado*this.lado;
    }
}