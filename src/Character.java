public abstract class Character {
    protected CombatStyle combatStyle;

    public Character(CombatStyle combatStyle) {
        this.combatStyle = combatStyle;
    }

    public abstract void performCombat();
}
