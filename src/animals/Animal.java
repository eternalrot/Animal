package animals;

public abstract class Animal implements AnimalMove, AnimalName {
    protected String name;

    public Animal() {}
    public Animal(String name) { this.name = name; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public abstract void eat();
    public abstract void getVoice();
}