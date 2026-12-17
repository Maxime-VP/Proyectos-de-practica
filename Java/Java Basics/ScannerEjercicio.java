import java.util.Scanner;

class ScannerEjercicio {
    public static void main(String[] args) {

        double width, height, area;

        Scanner scanner = new Scanner(System.in);

        System.out.print("Ingrese el ancho del rectángulo: ");
        width = scanner.nextDouble();

        System.out.print("Ingrese la altura del rectángulo: ");
        height = scanner.nextDouble();

        area = width * height;
        System.out.println("El área del rectángulo es: " + area);
        
    }
}