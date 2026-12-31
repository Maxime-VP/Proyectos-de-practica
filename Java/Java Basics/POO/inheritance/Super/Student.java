class Student extends Person{

    double gpa;

    public Student(String name, String last, double gpa) {
        super(name, last);
        this.gpa = gpa;
    }

    void showAll(){
        System.out.println(super.name);
        System.out.println(super.last);
        System.out.println(this.gpa);
    }

    
}