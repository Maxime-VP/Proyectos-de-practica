class Main{
    public static void main(String[] args) {
        // abstract -> se usa para definir clases y metodos abstractos
                    // la abstraccion esconde los detalles de implementacion
                    // No se puede instanciar una clase abstracta
                    // pueden contener metodos abstractos (que deben ser implementados)
                    // pueden contener metodos concretos (que son heredados)

        //Shape shape = new Shape(); Esto es invalido porque Shape es una clase abstracta

        Square square = new Square(10);
        Triangle triangle = new Triangle(10,5);

        square.displaySomething();

        System.out.println("El area del triangulo es " + triangle.area());
        System.out.println("El area del cuadrado es " + square.area());
    }
}