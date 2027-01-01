public class Fish implements Prey, Predator {
    @Override
    public void flee() {
        System.out.println("El pez esta huyendo");
    }

    @Override
    public void hunt() {
        System.out.println("El pez esta cazando");
    }
}