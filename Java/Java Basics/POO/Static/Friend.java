class Friend {

    static int number_of_friends = 0;
    String name;

    Friend(String name){
        this.name = name;
        number_of_friends++;
    }

    void printName(){
        System.out.println(this.name);
    }

    static void friendsNumber(){
        System.out.println("Number of friends: " + number_of_friends);
    }

}