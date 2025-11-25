package Lab8_task2;

public class Fish extends Animal {
    private String scaleColor;

    public Fish() {
        super();
        this.scaleColor = "black";
    }

    public Fish(String name, int age, int weight, String scaleColor) {
        super(name, age, weight);
        this.scaleColor = scaleColor;
    }

    public Fish(String name, String scaleColor) {
        super(name);
        this.scaleColor = scaleColor;
    }

    public String getScaleColor() {
        return scaleColor;
    }

    public void setScaleColor(String scaleColor) {
        this.scaleColor = scaleColor;
    }

    @Override
    public void eat(String food) {
        System.out.println(getName() + " the fish eats" + food);
    }

    @Override
    public String getVoice() {
        return "blub";
    }


    public void swim() {
        System.out.println(getName() + " the fish swims");
    }

    @Override
    public String toString() {
        return "Fish{" + "name='" + getName() + '\'' +
                ", age=" + getAge() +
                ", weight=" + getWeight() +
                ", scaleColor='" + getScaleColor() + '\'' +
                '}';
    }
}