package animals;

public class Bird extends Animal {
    public Bird(String name) { super(name); }

    @Override public void eat() { System.out.println("Bird eats"); }
    @Override public void getVoice() { System.out.println("Bird chirps"); }
}