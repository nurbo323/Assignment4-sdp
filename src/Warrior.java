public class Warrior extends Character {
    public Warrior(CombatStyle combatStyle) {
        super(combatStyle);
    }

    @Override
    public void performCombat() {
        System.out.println("Warrior's actions:");
        combatStyle.fight();
    }
}
