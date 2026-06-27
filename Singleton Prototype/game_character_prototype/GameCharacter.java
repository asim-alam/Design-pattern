import java.util.ArrayList;
import java.util.List;

public abstract class GameCharacter implements Cloneable {
    protected String name;
    protected int health;
    protected String weapon;
    protected String armor;
    protected List<String> skillSet;
    protected String animationProfile;

    protected GameCharacter(String name, int health, String weapon, String armor, String animationProfile) {
        this.name = name;
        this.health = health;
        this.weapon = weapon;
        this.armor = armor;
        this.animationProfile = animationProfile;
        this.skillSet = new ArrayList<>();
    }

    @Override
    public GameCharacter clone() {
        try {
            GameCharacter copy = (GameCharacter) super.clone();
            copy.skillSet = new ArrayList<>(this.skillSet);
            return copy;
        } catch (CloneNotSupportedException e) {
            throw new RuntimeException("Character could not be cloned", e);
        }
    }

    public void addSkill(String skill) {
        skillSet.add(skill);
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setHealth(int health) {
        this.health = health;
    }

    public void setWeapon(String weapon) {
        this.weapon = weapon;
    }

    public void attack() {
        System.out.println(name + " attacks with " + weapon + ".");
    }

    public void move() {
        System.out.println(name + " moves using " + animationProfile + " animation.");
    }

    public void displayCharacterInfo() {
        System.out.println("Name: " + name);
        System.out.println("Health: " + health);
        System.out.println("Weapon: " + weapon);
        System.out.println("Armor: " + armor);
        System.out.println("Animation: " + animationProfile);
        System.out.println("Skills:");
        for (String skill : skillSet) {
            System.out.println("- " + skill);
        }
    }
}
