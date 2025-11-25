package Lab8_task2;

public class Pigeon extends Bird implements AnimalBehavior {
    private String species;

    public Pigeon() {
        super();
        this.species = "Rock Dove";
    }

    public Pigeon(String name, int age, int weight, String featherColor, String species) {
        super(name, age, weight, featherColor);
        this.species = species;
    }

    public Pigeon(String name, String species) {
        super(name, "Gray");
        this.species = species;
    }

    public String getSpecies() {
        return species;
    }

    public void setSpecies(String species) {
        this.species = species;
    }

    @Override
    public void eat(String food) {
        System.out.println(getName() + " the pigeon pecks " + food);
    }

    @Override
    public String getVoice() {
        return "coo";
    }

    public void coo() {
        System.out.println(getName() + " goes: " + getVoice());
    }
    @Override
    public void sleep() {
        System.out.println(getName() + " the pigeon sleeps on a branch.");
    }

    @Override
    public void move() {
        System.out.println(getName() + " the pigeon flies.");
    }
    @Override
    public String toString() {
        return "Pigeon{" + "name='" + getName() + '\'' +
                ", age=" + getAge() +
                ", weight=" + getWeight() +
                ", featherColor='" + getFeatherColor() + '\'' +
                ", species='" + getSpecies() + '\'' +
                '}';
    }
}