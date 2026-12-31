abstract class Shape{

    double area;

    abstract double area();

    void displaySomething(){ //concrete method
        System.out.println("This is a shape");
    }

}