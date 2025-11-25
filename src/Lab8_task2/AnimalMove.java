package Lab8_task2;


public interface AnimalMove {
    default void move() {
        System.out.println(this.getClass().getSimpleName() + " moves (generic animal movement).");
    }
}