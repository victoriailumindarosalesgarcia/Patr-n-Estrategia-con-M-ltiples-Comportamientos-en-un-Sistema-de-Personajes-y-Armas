package strategy.characters;

import strategy.weapons.WeaponBehavior;
import strategy.movement.MoveBehavior;

public class Warrior extends Character {
    public Warrior(WeaponBehavior weapon, MoveBehavior moveBehavior) {
        super(weapon, moveBehavior);
    }

    @Override
    public void display() {
        System.out.println("Soy un guerrero.");
    }
}
