package strategy.weapons;

public class Axe implements WeaponBehavior {
    @Override
    public void attack() {
        System.out.println("Ataca con un hacha pesada.");
    }
}
