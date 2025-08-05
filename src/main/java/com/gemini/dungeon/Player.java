package com.gemini.dungeon;

public class Player {
    private int health;
    private int maxHealth = 6;
    private int speed;
    private int attack;
    private int defense;
    private int range;
    private Position position;
    private CharacterClass characterClass;

    public Player(CharacterClass characterClass) {
        this.health = maxHealth;
        this.speed = 1;
        this.attack = 1;
        this.defense = 1;
        this.range = 2;
        this.characterClass = characterClass;
    }

    // Getters and Setters
    public int getHealth() {
        return health;
    }

    public void setHealth(int health) {
        this.health = Math.min(health, maxHealth);
    }
    
    public void takeDamage(int damage) {
        this.health -= damage;
    }

    public int getSpeed() {
        return speed;
    }

    public void increaseSpeed() {
        this.speed++;
    }

    public int getAttack() {
        return attack;
    }

    public void increaseAttack() {
        this.attack++;
    }

    public int getDefense() {
        return defense;
    }

    public void increaseDefense() {
        this.defense++;
    }

    public int getRange() {
        return range;
    }

    public void increaseRange() {
        this.range++;
    }

    public Position getPosition() {
        return position;
    }

    public void setPosition(Position position) {
        this.position = position;
    }

    public CharacterClass getCharacterClass() {
        return characterClass;
    }
    
    public boolean isAlive() {
        return this.health > 0;
    }

    public void heal() {
        this.health = maxHealth;
    }
}
