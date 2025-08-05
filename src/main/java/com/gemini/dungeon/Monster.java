package com.gemini.dungeon;

public class Monster {
    private int health;
    private int speed;
    private int attack;
    private int defense;
    private int range;
    private Position position;

    public Monster(int health, int speed, int attack, int defense, int range, Position position) {
        this.health = health;
        this.speed = speed;
        this.attack = attack;
        this.defense = defense;
        this.range = range;
        this.position = position;
    }

    // Getters and Setters
    public int getHealth() {
        return health;
    }

    public void setHealth(int health) {
        this.health = health;
    }

    public int getSpeed() {
        return speed;
    }

    public int getAttack() {
        return attack;
    }

    public int getDefense() {
        return defense;
    }

    public int getRange() {
        return range;
    }

    public Position getPosition() {
        return position;
    }

    public void setPosition(Position position) {
        this.position = position;
    }

    public boolean isAlive() {
        return this.health > 0;
    }
}
