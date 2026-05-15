package strategy;

import strategy.characters.Archer;
import strategy.characters.Warrior;
import strategy.movement.Run;
import strategy.movement.Teleport;
import strategy.movement.Walk;
import strategy.weapons.Axe;
import strategy.weapons.Bow;
import strategy.weapons.Sword;

public class Main {
    public static void main(String[] args) {
        Warrior warrior = new Warrior(new Sword(), new Run());
        Archer archer = new Archer(new Bow(), new Walk());

        System.out.println("=== Comportamientos iniciales ===");
        warrior.display();
        warrior.performAttack();
        warrior.performMove();

        System.out.println();

        archer.display();
        archer.performAttack();
        archer.performMove();

        System.out.println("\n=== Cambio dinámico de comportamientos ===");
        warrior.setWeapon(new Axe());
        warrior.setMoveBehavior(new Teleport());
        warrior.display();
        warrior.performAttack();
        warrior.performMove();

        System.out.println();

        archer.setWeapon(new Sword());
        archer.setMoveBehavior(new Run());
        archer.display();
        archer.performAttack();
        archer.performMove();
    }
}
