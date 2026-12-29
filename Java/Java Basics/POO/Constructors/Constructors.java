public class Constructors {
    public static void main(String[] args) {
        Student student = new Student("SpongeBob", 30, 3.4, true);
        System.out.println(student.name);

        Student student2 = new Student("Pattrick", 28, 2.1, false);
        System.out.println(student2.name);
        System.out.println("");

        student.showEverything();
        student2.showEverything();
    }
}