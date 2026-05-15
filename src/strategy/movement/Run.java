package strategy.movement;

public class Run implements MoveBehavior {
    @Override
    public void move() {
        System.out.println("Se mueve corriendo rápidamente.");
    }
}
