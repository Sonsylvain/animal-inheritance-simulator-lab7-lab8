package Lab7_task2;

public class Blowfish extends Fish {
    private int diameter;

    public Blowfish() {
        super();
        this.diameter = 1;
    }

    public Blowfish(String name, int age, int weight,String scaleColor, int diameter) {
        super(name, age, weight, scaleColor);
        this.diameter = diameter;
    }

    public Blowfish(String name, int diameter) {
        super(name, "green");
        this.diameter = diameter;
    }

    public int getDiameter() {
        return diameter;
    }

    public void setDiameter(int diameter) {
        this.diameter = diameter;
    }

    @Override
    public void eat(String food) {
        System.out.println(getName() + " the blowfish eats " + food);
    }

    @Override
    public String getVoice() {
        return "silent";
    }

    public void puffUp() {
        System.out.println(getName() + " puffs up to appear larger.");
    }

    @Override
    public String toString() {
        return "Blowfish{" + "name='" + getName() + '\'' +
                ", age=" + getAge() +
                ", weight=" + getWeight() +
                ", scaleColor=" + getScaleColor() +
                ", diameter=" + getDiameter() +
                '}';
    }
}