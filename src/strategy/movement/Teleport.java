package strategy.movement;

public class Teleport implements MoveBehavior {
    @Override
    public void move() {
        System.out.println("Se mueve teletransportándose.");
    }
}
