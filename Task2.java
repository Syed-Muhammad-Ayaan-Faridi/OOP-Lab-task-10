abstract class Character {
    protected int health;
    protected int attackPower;
    protected String name;

    public Character(String name, int health, int attackPower) {
        this.name = name;
        this.health = health;
        this.attackPower = attackPower;
    }

    public abstract void specialAbility();

    public void attack(Character target) {
        target.health -= this.attackPower;
        System.out.println(this.name + " attacks " + target.name + " for " + this.attackPower + " damage!");
        System.out.println(target.name + " remaining health: " + target.health);
    }
}

class Warrior extends Character {

    public Warrior(String name, int health, int attackPower) {
        super(name, health, attackPower);
    }

    @Override
    public void specialAbility() {
        attackPower *= 2;
        System.out.println(name + " uses Warrior Rage! Attack power doubled to " + attackPower);
    }
}

class Mage extends Character {

    public Mage(String name, int health, int attackPower) {
        super(name, health, attackPower);
    }

    @Override
    public void specialAbility() {
        attackPower += 20;
        System.out.println(name + " casts Magic Boost! Attack power increased to " + attackPower);
    }
}

class Archer extends Character {

    public Archer(String name, int health, int attackPower) {
        super(name, health, attackPower);
    }

    @Override
    public void specialAbility() {
        attackPower += 15;
        System.out.println(name + " uses Precision Shot! Attack power increased to " + attackPower);
    }
}

public class Task2 {
    public static void main(String[] args) {
        Character warrior = new Warrior("Thor", 150, 30);
        Character mage = new Mage("Merlin", 100, 25);
        Character archer = new Archer("Legolas", 120, 20);

        System.out.println("Special Abilities");
        warrior.specialAbility();
        mage.specialAbility();
        archer.specialAbility();

        System.out.println("\nBattle Simulation");
        warrior.attack(mage);
        mage.attack(archer);
        archer.attack(warrior);
    }
}

