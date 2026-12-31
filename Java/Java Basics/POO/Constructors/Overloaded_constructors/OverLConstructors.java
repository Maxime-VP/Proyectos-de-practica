public class OverLConstructors {
    
    public static void main(String[] args) {
        User user1 = new User("Huntermaxime", "hunt@gmail.com", 29);
        User user2 = new User("Hunter", "unter@live.com");
        User user3 = new User("Huntermaxime");

        user1.printAll();
        user2.printAll();
        user3.printAll();
    }
    
}