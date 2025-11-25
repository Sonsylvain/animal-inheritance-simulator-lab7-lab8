package Lab8_task2;

public class Dog extends Mammal implements AnimalBehavior{
    private String breed;

    public Dog() {
        super();
        this.breed = "Mixed";
    }

    public Dog(String name, int age, int weight, String order, String breed) {
        super(name, age, weight, order);
        this.breed = breed;
    }

    public Dog(String name, String breed) {
        super(name, "????");
        this.breed = breed;
    }

    public String getBreed() {
        return breed;
    }

    public void setBreed(String breed) {
        this.breed = breed;
    }

    @Override
    public void eat(String food) {
        System.out.println(getName() + " the dog eats " + food);
    }

    @Override
    public String getVoice() {
        return "woof";
    }

    public void bark() {
        System.out.println(getName() + " says: " + getVoice());
    }
    @Override
    public void sleep() {
        System.out.println(getName() + " the dog sleeps in its kennel.");
    }

    @Override
    public void move() {
        System.out.println(getName() + " the dog runs.");
    }
    @Override
    public String toString() {
        return "Dog{" + "name='" + getName() + '\'' +
                ", age=" + getAge() +
                ", weight=" + getWeight() +
                ", order='" + getOrder() + '\'' +
                ", breed='" + getBreed() + '\'' +
                '}';
    }
}