package com.gemini.dungeon;

import java.util.Comparator;
import java.util.Optional;

public class GameController {
    private Player player;
    private Dungeon dungeon;
    private GameState gameState;
    private int[] energyDice;
    private int turn;
    
    private int totalSpeed;
    private int totalAttack;
    private int totalDefense;

    public GameController() {
        this.gameState = GameState.START_MENU;
    }

    public void initGame(CharacterClass characterClass) {
        this.player = new Player(characterClass);
        this.dungeon = new Dungeon(player);
        this.dungeon.setupLevel(1);
        this.turn = 1;
        this.gameState = GameState.ENERGY_PHASE;
    }

    public void nextTurn() {
        // This will be called by a UI button
        monsterMovementPhase();
        monsterAttackPhase();

        if (!player.isAlive()) {
            gameState = GameState.GAME_OVER;
            return;
        }
        
        if (dungeon.getMonsters().stream().allMatch(m -> !m.isAlive())) {
            gameState = GameState.LEVEL_END;
            return;
        }

        turn++;
        gameState = GameState.ENERGY_PHASE;
    }

    public void rollEnergyDice() {
        this.energyDice = new int[]{Dice.roll(), Dice.roll(), Dice.roll()};
        // In a real UI, the player would assign these. For now, auto-assign.
        this.totalSpeed = player.getSpeed() + energyDice[0];
        this.totalAttack = player.getAttack() + energyDice[1];
        this.totalDefense = player.getDefense() + energyDice[2];
        this.gameState = GameState.PLAYER_TURN;
    }

    public boolean playerMove(Position newPosition) {
        int cost = dungeon.calculateRange(player.getPosition(), newPosition);
        if (totalSpeed >= cost && !dungeon.isWall(newPosition) && dungeon.getMonsterAt(newPosition) == null) {
            player.setPosition(newPosition);
            totalSpeed -= cost;
            return true;
        }
        return false;
    }

    public boolean playerAttack(Monster target) {
        int cost = target.getDefense();
        if (totalAttack >= cost && 
            dungeon.calculateRange(player.getPosition(), target.getPosition()) <= player.getRange() &&
            dungeon.hasLineOfSight(player.getPosition(), target.getPosition())) {
            
            target.setHealth(target.getHealth() - 1);
            totalAttack -= cost;
            
            if (!target.isAlive()) {
                 if (dungeon.getMonsters().stream().allMatch(m -> !m.isAlive())) {
                    gameState = GameState.LEVEL_END;
                }
            }
            return true;
        }
        return false;
    }

    private void monsterMovementPhase() {
        for (Monster monster : dungeon.getMonsters()) {
            if (monster.isAlive()) {
                // Simplified movement logic
                int rangeToPlayer = dungeon.calculateRange(monster.getPosition(), player.getPosition());
                if (rangeToPlayer > monster.getRange()) {
                     Position monsterPos = monster.getPosition();
                     Position playerPos = player.getPosition();
                     int newX = monsterPos.getX();
                     int newY = monsterPos.getY();
                     if (monsterPos.getX() < playerPos.getX()) newX++;
                     else if (monsterPos.getX() > playerPos.getX()) newX--;
                     if (monsterPos.getY() < playerPos.getY()) newY++;
                     else if (monsterPos.getY() > playerPos.getY()) newY--;
                     Position newPos = new Position(newX, newY);
                     if (!dungeon.isWall(newPos) && dungeon.getMonsterAt(newPos) == null && !newPos.equals(player.getPosition())) {
                         monster.setPosition(newPos);
                     }
                }
            }
        }
    }

    private void monsterAttackPhase() {
        int totalMonsterAttack = 0;
        for (Monster monster : dungeon.getMonsters()) {
            if (monster.isAlive() && 
                dungeon.calculateRange(monster.getPosition(), player.getPosition()) <= monster.getRange() &&
                dungeon.hasLineOfSight(monster.getPosition(), player.getPosition())) {
                totalMonsterAttack += monster.getAttack();
            }
        }

        if (totalMonsterAttack > 0) {
            int damageToPlayer = (int) Math.floor((double) totalMonsterAttack / totalDefense);
            if (damageToPlayer > 0) {
                player.takeDamage(damageToPlayer);
            }
        }
    }
    
    public void applyLevelEndUpgrade(String skill) {
        switch(skill.toLowerCase()) {
            case "heal": player.heal(); break;
            case "speed": player.increaseSpeed(); break;
            case "attack": player.increaseAttack(); break;
            case "defense": player.increaseDefense(); break;
            case "range": player.increaseRange(); break;
        }

        if (dungeon.getLevel() + 1 > 12) {
            gameState = GameState.GAME_WON;
        } else {
            dungeon.setupLevel(dungeon.getLevel() + 1);
            turn = 1;
            gameState = GameState.ENERGY_PHASE;
        }
    }

    // Getters for the UI
    public Dungeon getDungeon() { return dungeon; }
    public Player getPlayer() { return player; }
    public GameState getGameState() { return gameState; }
    public int[] getEnergyDice() { return energyDice; }
    public int getTotalSpeed() { return totalSpeed; }
    public int getTotalAttack() { return totalAttack; }
    public int getTotalDefense() { return totalDefense; }
    public int getTurn() { return turn; }
}
