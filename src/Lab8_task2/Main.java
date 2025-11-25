package Lab8_task2;

public class Main {
    public static void main(String[] args) {
        Animal[] zoo = new Animal[6];


        zoo[0] = new Fish("Nessie", 9, 4, "yellow");
        zoo[1] = new Blowfish("kraken", 4, 6, "green", 10);
        zoo[2] = new Mammal("Griffin", 8, 10, "carnivora");
        zoo[3] = new Dog("Cerberus", 15, 9, "canidae", "Golden Retriever");
        zoo[4] = new Bird("Phoenix", 18, 15, "red");
        zoo[5] = new Pigeon("Roc", 13, 25, "brown", "Oriental Roller");

        for (Animal animal : zoo) {
            System.out.println(animal);
            System.out.println(  animal.getVoice());
            System.out.println();
        }

        System.out.println("=== move() on all Animal objects (AnimalMove) ===");
        for (Animal animal : zoo) {
            animal.move();
        }

        System.out.println();
        System.out.println("=== AnimalName.name() for all Animal objects ===");
        for (Animal animal : zoo) {
            AnimalName.name(animal.getName());
        }

        System.out.println();
        System.out.println("=== sleep() on AnimalBehavior array ===");
        AnimalBehavior[] behaviors = new AnimalBehavior[3];
        behaviors[0] = new Dog("Rex", "german shepherd");
        behaviors[1] = new Pigeon("Blue", "Rock Dove");
        behaviors[2] = new Blowfish("Bubbles", 5);

        for (AnimalBehavior behavior : behaviors) {
            behavior.sleep();
        }
    }
}