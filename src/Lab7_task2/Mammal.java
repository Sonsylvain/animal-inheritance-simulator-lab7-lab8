package Lab7_task2;

public class Mammal extends Animal {
    private String order;

    public Mammal() {
        super();
        this.order = "Unknown";
    }

    public Mammal(String name, int age, int weight, String order) {
        super(name, age, weight);
        this.order = order;
    }

    public Mammal(String name, String order) {
        super(name);
        this.order = order;
    }

    public String getOrder() {
        return order;
    }

    public void setOrder(String order) {
        this.order = order;
    }

    @Override
    public void eat(String food) {
        System.out.println(getName() + " the mammal is eating" + food);
    }

    @Override
    public String getVoice() {
        return "mammal sound";
    }

    public void hunt() {
        System.out.println(getName() + " is hunting prey.");
    }


    @Override
    public String toString() {
        return "Mammal{" + "name='" + getName() + '\'' +
                ", age=" + getAge() +
                ", weight=" + getWeight() +
                ", order='" + getOrder() + '\'' +
                '}';
    }
}