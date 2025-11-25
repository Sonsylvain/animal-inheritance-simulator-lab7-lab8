package Lab7_task2;

public class Bird extends Animal {
    private String featherColor;

    public Bird() {
        super();
        this.featherColor = "Black";
    }

    public Bird(String name, int age, int weight, String featherColor) {
        super(name, age, weight);
        this.featherColor = featherColor;
    }

    public Bird(String name, String featherColor) {
        super(name);
        this.featherColor = featherColor;
    }

    public String getFeatherColor() {
        return featherColor;
    }

    public void setFeatherColor(String featherColor) {
        this.featherColor = featherColor;
    }

    @Override
    public void eat(String food) {
        System.out.println(getName() + " the bird pecks "  + food);
    }

    @Override
    public String getVoice() {
        return "chirp";
    }

    public void fly() {
        System.out.println(getName() + " is flying.");
    }

    @Override
    public String toString() {
        return "Bird{" + "name='" + getName() + '\'' +
                ", age=" + getAge() +
                ", weight=" + getWeight() +
                ", featherColor='" + getFeatherColor() + '\'' +
                '}';
    }
}