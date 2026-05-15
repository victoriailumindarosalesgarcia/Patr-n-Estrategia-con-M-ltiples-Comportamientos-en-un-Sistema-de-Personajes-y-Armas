package strategy.characters;

import strategy.weapons.WeaponBehavior;
import strategy.movement.MoveBehavior;

public class Archer extends Character {
    public Archer(WeaponBehavior weapon, MoveBehavior moveBehavior) {
        super(weapon, moveBehavior);
    }

    @Override
    public void display() {
        System.out.println("Soy un arquero.");
    }
}
