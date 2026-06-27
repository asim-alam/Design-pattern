public class CharacterFactory {
    private GameCharacter warriorTemplate;
    private GameCharacter mageTemplate;
    private GameCharacter archerTemplate;

    public CharacterFactory(GameCharacter warriorTemplate, GameCharacter mageTemplate, GameCharacter archerTemplate) {
        this.warriorTemplate = warriorTemplate;
        this.mageTemplate = mageTemplate;
        this.archerTemplate = archerTemplate;
    }

    public GameCharacter createEnemy() {
        GameCharacter enemy = warriorTemplate.clone();
        enemy.setName("Enemy Warrior");
        enemy.setHealth(120);
        enemy.setWeapon("Rusty Sword");
        enemy.addSkill("Heavy Strike");
        return enemy;
    }

    public GameCharacter createBoss() {
        GameCharacter boss = mageTemplate.clone();
        boss.setName("Fire Boss");
        boss.setHealth(300);
        boss.setWeapon("Flame Staff");
        boss.addSkill("Meteor Storm");
        return boss;
    }

    public GameCharacter spawnNPC() {
        GameCharacter npc = archerTemplate.clone();
        npc.setName("Forest Guard");
        npc.setHealth(90);
        npc.setWeapon("Wooden Bow");
        npc.addSkill("Area Patrol");
        return npc;
    }
}
