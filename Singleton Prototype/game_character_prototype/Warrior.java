public class Warrior extends GameCharacter {
    public Warrior(String name, int health, String weapon, String armor, String animationProfile) {
        super(name, health, weapon, armor, animationProfile);
    }

    public void equipSword(String swordName) {
        weapon = swordName;
        System.out.println(name + " equipped " + swordName + ".");
    }

    public void shieldBlock() {
        System.out.println(name + " blocks the attack with a shield.");
    }
}
