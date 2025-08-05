package com.gemini.dungeon;

import java.util.ArrayList;
import java.util.List;
import com.gemini.dungeon.LevelRepository.LevelData;
import com.gemini.dungeon.LevelRepository.MonsterData;

public class Dungeon {
    private TileType[][] layout;
    private int level;
    private List<Monster> monsters;
    private Player player;

    public Dungeon(Player player) {
        this.player = player;
        this.monsters = new ArrayList<>();
    }

    public void setupLevel(int level) {
        this.level = level;
        this.monsters.clear();
        
        LevelData levelData = LevelRepository.getLevel(level);
        if (levelData == null) {
            // Or handle game completion
            System.out.println("Level data not found for level " + level);
            return;
        }

        this.layout = levelData.layout;
        MonsterData monsterData = levelData.monsterData;

        for (Position pos : levelData.monsterPositions) {
            monsters.add(new Monster(monsterData.health, monsterData.speed, monsterData.attack, monsterData.defense, monsterData.range, pos));
        }

        // Find stairs to position player
        for (int y = 0; y < layout.length; y++) {
            for (int x = 0; x < layout[0].length; x++) {
                if (layout[y][x] == TileType.STAIRS) {
                    player.setPosition(new Position(x, y));
                    break;
                }
            }
        }
    }
    
    public Monster getMonsterAt(Position position) {
        for (Monster monster : monsters) {
            if (monster.isAlive() && monster.getPosition().equals(position)) {
                return monster;
            }
        }
        return null;
    }

    public boolean isWall(Position position) {
        if (position.getY() < 0 || position.getY() >= layout.length || position.getX() < 0 || position.getX() >= layout[0].length) {
            return true; // Out of bounds is a wall
        }
        return layout[position.getY()][position.getX()] == TileType.WALL;
    }
    
    public int calculateRange(Position p1, Position p2) {
        int dx = Math.abs(p1.getX() - p2.getX());
        int dy = Math.abs(p1.getY() - p2.getY());
        
        int diagonalMoves = Math.min(dx, dy);
        int orthogonalMoves = Math.max(dx, dy) - diagonalMoves;
        return (diagonalMoves * 3) + (orthogonalMoves * 2);
    }

    public boolean hasLineOfSight(Position p1, Position p2) {
        // Simplified line of sight
        int x0 = p1.getX();
        int y0 = p1.getY();
        int x1 = p2.getX();
        int y1 = p2.getY();

        if (Math.abs(x0 - x1) <= 1 && Math.abs(y0 - y1) <= 1) {
            return true;
        }

        Position midPoint = new Position((x0 + x1) / 2, (y0 + y1) / 2);
        if (isWall(midPoint)) {
            return false;
        }
        
        return true;
    }

    public List<Monster> getMonsters() {
        return monsters;
    }

    public Player getPlayer() {
        return player;
    }
    
    public int getLevel() {
        return level;
    }

    public TileType[][] getLayout() {
        return layout;
    }
}
