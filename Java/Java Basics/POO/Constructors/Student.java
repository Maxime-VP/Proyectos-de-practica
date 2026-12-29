public class Student {
    String name;
    int age;
    double gpa;
    boolean isEnrolled;

    //Constructor, se ejecuta cuando se crea una clase
    Student(String name , int age, double gpa, boolean isEnrolled){

        this.name = name;
        this.age = age;
        this.gpa = gpa;
        this.isEnrolled = isEnrolled;

    }

    void showEverything(){

        System.out.println("The info on this student is:");
        System.out.println(this.name);
        System.out.println(this.age);
        System.out.println(this.gpa);
        System.out.println(this.isEnrolled);
        System.out.println();
    }

}