package animals;

public class Dog extends Mammal implements AnimalBehavior {
    public Dog(String name) { super(name); }

    @Override public void eat() { System.out.println("Dog eats"); }
    @Override public void getVoice() { System.out.println("Dog barks"); }
    @Override public void sleep() { System.out.println("Dog sleeps"); }
    @Override public void move() { System.out.println("Dog runs"); }
}