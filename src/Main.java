public class Main {
    public static void main(String[] args) {
        CombatStyle swordFighting = new SwordFighting();
        CombatStyle magicFighting = new MagicFighting();

        Character warrior = new Warrior(swordFighting);
        Wizard wizard = new Wizard(magicFighting);

        warrior.performCombat();

        System.out.println();

        wizard.performCombat();
        wizard.drinkPotion();
    }
}