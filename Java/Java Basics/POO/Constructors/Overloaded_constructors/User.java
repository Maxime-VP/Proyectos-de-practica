public class User {
    String username;
    String email;
    int age;

    User(String username, String email, int age ){
        this.username = username;
        this.email = email;
        this.age = age;
    }

    User(String username, String email){
        this.username = username;
        this.email = email;
        this.age = -1;
    }

    User(String username){
        this.username = username;
        this.email = "Not provided";
        this.age = -1;
    }

    void printAll(){
        System.out.println("This user info is:");
        System.out.println(this.username);
        System.out.println(this.email);
        System.out.println(this.age);
        System.out.println("");
    }
}