package Lab7_task2;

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

        System.out.println();

        zoo[0].eat("algae");
        zoo[1].eat("small crustaceans");
        zoo[2].eat("venison");
        zoo[3].eat("kibble");
        zoo[4].eat("millet");
        zoo[5].eat("mixed grain");

        System.out.println();

        ((Fish) zoo[0]).swim();
        ((Blowfish) zoo[1]).puffUp();
        ((Mammal) zoo[2]).hunt();
        ((Dog) zoo[3]).bark();
        ((Bird) zoo[4]).fly();
        ((Pigeon) zoo[5]).coo();

    }
}