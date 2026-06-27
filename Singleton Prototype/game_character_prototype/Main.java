public class Main {
    public static void main(String[] args) {
        GameCharacter warriorTemplate = new Warrior(
            "Warrior Template",
            150,
            "Iron Sword",
            "Steel Armor",
            "warrior_run"
        );
        warriorTemplate.addSkill("Slash");
        warriorTemplate.addSkill("Shield Guard");

        GameCharacter mageTemplate = new Mage(
            "Mage Template",
            100,
            "Magic Staff",
            "Wizard Robe",
            "mage_float"
        );
        mageTemplate.addSkill("Fireball");
        mageTemplate.addSkill("Healing Light");

        GameCharacter archerTemplate = new Archer(
            "Archer Template",
            110,
            "Long Bow",
            "Leather Armor",
            "archer_roll"
        );
        archerTemplate.addSkill("Arrow Shot");
        archerTemplate.addSkill("Silent Step");

        CharacterFactory factory = new CharacterFactory(warriorTemplate, mageTemplate, archerTemplate);

        GameCharacter enemy = factory.createEnemy();
        GameCharacter boss = factory.createBoss();
        GameCharacter npc = factory.spawnNPC();

        enemy.displayCharacterInfo();
        enemy.attack();
        System.out.println();

        boss.displayCharacterInfo();
        boss.move();
        System.out.println();

        npc.displayCharacterInfo();
        npc.attack();
    }
}
