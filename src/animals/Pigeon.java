package animals;

public class Pigeon extends Bird implements AnimalBehavior {
    public Pigeon(String name) { super(name); }

    @Override public void eat() { System.out.println("Pigeon eats"); }
    @Override public void getVoice() { System.out.println("Pigeon coos"); }
    @Override public void sleep() { System.out.println("Pigeon sleeps"); }
    @Override public void move() { System.out.println("Pigeon flies"); }
}