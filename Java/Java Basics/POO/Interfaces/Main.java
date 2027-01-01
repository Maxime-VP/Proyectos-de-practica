class Main {
    public static void main(String[] args) {
        // interface -> A diferencia de herencia, una clase puede implementar multiples interfaces
                    //se usa para definir interfaces
                    // la interfaz es un contrato que define un conjunto de metodos que una clase debe implementar
                    // No se puede instanciar una interfaz
                    // pueden contener metodos abstractos (que deben ser implementados)
                    // pueden contener metodos default (que son heredados)

        //Prey prey = new Prey(); Esto es invalido porque Prey es una interfaz
        //Predator predator = new Predator(); Esto es invalido porque Predator es una interfaz

        Rabbit rabbit = new Rabbit();
        rabbit.flee();

        Hawk hawk = new Hawk();
        hawk.hunt();

        Fish fish = new Fish();
        fish.flee();
        fish.hunt();
    }
}