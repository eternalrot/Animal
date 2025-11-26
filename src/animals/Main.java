package animals;

public class Main {
    public static void main(String[] args) {
        Animal[] animals = new Animal[] {
                new Dog("Rex"),
                new Pigeon("Pigi"),
                new Blowfish("Bloo")
        };
        System.out.println("Move");
        for (Animal i : animals) {
            i.move();
        }
        System.out.println("Names");
        for (Animal i : animals) {
            AnimalName.name(i.getName());
        }
        AnimalBehavior[] behaviors = new AnimalBehavior[] {
                new Dog("Rex"),
                new Pigeon("Pigi"),
                new Blowfish("Bloo")
        };
        System.out.println("Sleep");
        for (AnimalBehavior i : behaviors) {
            i.sleep();
        }
    }
}