package strategy.weapons;

public class Bow implements WeaponBehavior {
    @Override
    public void attack() {
        System.out.println("Ataca disparando una flecha con arco.");
    }
}
