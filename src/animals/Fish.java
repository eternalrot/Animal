package animals;

public class Fish extends Animal {
    public Fish() {}
    public Fish(String name) { super(name); }

    @Override public void eat() { System.out.println("Fish eats"); }
    @Override public void getVoice() { System.out.println("Fish makes bubbles"); }
}