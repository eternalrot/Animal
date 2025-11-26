package animals;

public class Mammal extends Animal {
    public Mammal() {}
    public Mammal(String name) { super(name); }

    @Override public void eat() { System.out.println("Mammal eats"); }
    @Override public void getVoice() { System.out.println("Mammal sound"); }
}