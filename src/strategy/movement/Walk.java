package strategy.movement;

public class Walk implements MoveBehavior {
    @Override
    public void move() {
        System.out.println("Se mueve caminando cuidadosamente.");
    }
}
