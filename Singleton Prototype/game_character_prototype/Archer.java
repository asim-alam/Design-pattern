public class Archer extends GameCharacter {
    public Archer(String name, int health, String weapon, String armor, String animationProfile) {
        super(name, health, weapon, armor, animationProfile);
    }

    public void shootArrow() {
        System.out.println(name + " shoots an arrow.");
    }

    public void quickDodge() {
        System.out.println(name + " quickly dodges the attack.");
    }
}
