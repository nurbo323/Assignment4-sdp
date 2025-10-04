public class Wizard extends Character {
    public Wizard(CombatStyle combatStyle) {
        super(combatStyle);
    }

    @Override
    public void performCombat() {
        System.out.println("Wizard's actions:");
        combatStyle.fight();
    }

    public void drinkPotion() {
        System.out.println("Potion is drunk");
    }
}
