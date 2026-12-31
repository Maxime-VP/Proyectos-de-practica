class staticKeyWord {
    public static void main(String[] args) {
        
        // static makes a variable or method belong to the class rather than to any specific object.
        // They are used for utility methods or shared resources.

        Friend friend1 = new Friend("Mateo");
        Friend friend2 = new Friend("Galo");
        Friend friend3 = new Friend("Max");
        Friend.friendsNumber();
        Friend friend4 = new Friend("Majo");
        Friend.friendsNumber();

        friend1.printName();
        friend2.printName();
        friend3.printName();
        friend4.printName();

    }
}