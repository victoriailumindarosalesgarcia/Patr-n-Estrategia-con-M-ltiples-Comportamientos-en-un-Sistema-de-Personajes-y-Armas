package strategy.characters;

import strategy.weapons.WeaponBehavior;
import strategy.movement.MoveBehavior;

public abstract class Character {
    protected WeaponBehavior weapon;
    protected MoveBehavior moveBehavior;

    public Character(WeaponBehavior weapon, MoveBehavior moveBehavior) {
        this.weapon = weapon;
        this.moveBehavior = moveBehavior;
    }

    public void performAttack() {
        weapon.attack();
    }

    public void performMove() {
        moveBehavior.move();
    }

    public void setWeapon(WeaponBehavior weapon) {
        this.weapon = weapon;
    }

    public void setMoveBehavior(MoveBehavior moveBehavior) {
        this.moveBehavior = moveBehavior;
    }

    public abstract void display();
}
