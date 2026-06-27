public class Mage extends GameCharacter {
    public Mage(String name, int health, String weapon, String armor, String animationProfile) {
        super(name, health, weapon, armor, animationProfile);
    }

    public void castSpell(String spellName) {
        System.out.println(name + " casts " + spellName + ".");
    }

    public void manaRecharge() {
        System.out.println(name + " recharges mana.");
    }
}
