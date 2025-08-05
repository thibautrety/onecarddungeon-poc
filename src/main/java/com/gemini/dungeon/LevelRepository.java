package com.gemini.dungeon;

import java.util.HashMap;
import java.util.Map;

public class LevelRepository {
    private static final Map<Integer, LevelData> levels = new HashMap<>();

    static {
        // Level 1 Data
        TileType[][] layout1 = {
            { TileType.MONSTER_START, TileType.FLOOR, TileType.MONSTER_START },
            { TileType.FLOOR, TileType.WALL, TileType.FLOOR },
            { TileType.FLOOR, TileType.FLOOR, TileType.WALL },
            { TileType.STAIRS, TileType.FLOOR, TileType.MONSTER_START }
        };
        MonsterData monster1 = new MonsterData(2, 5, 4, 4, 3);
        Position[] positions1 = { new Position(0, 0), new Position(2, 0), new Position(2, 3) };
        levels.put(1, new LevelData(layout1, monster1, positions1));

        // Level 2 Data (based on rulebook image)
        TileType[][] layout2 = {
            { TileType.FLOOR, TileType.MONSTER_START, TileType.FLOOR },
            { TileType.WALL, TileType.FLOOR, TileType.MONSTER_START },
            { TileType.FLOOR, TileType.WALL, TileType.FLOOR },
            { TileType.MONSTER_START, TileType.FLOOR, TileType.STAIRS }
        };
        MonsterData monster2 = new MonsterData(4, 5, 4, 4, 0); // Range not specified, assuming 0 for now
        Position[] positions2 = { new Position(1, 0), new Position(2, 1), new Position(0, 3) };
        levels.put(2, new LevelData(layout2, monster2, positions2));
        
        // ... Data for other levels would be added here
    }

    public static LevelData getLevel(int level) {
        return levels.get(level);
    }

    // Helper classes to store the data
    public static class LevelData {
        public final TileType[][] layout;
        public final MonsterData monsterData;
        public final Position[] monsterPositions;

        public LevelData(TileType[][] layout, MonsterData monsterData, Position[] monsterPositions) {
            this.layout = layout;
            this.monsterData = monsterData;
            this.monsterPositions = monsterPositions;
        }
    }

    public static class MonsterData {
        public final int health, speed, attack, defense, range;

        public MonsterData(int health, int speed, int attack, int defense, int range) {
            this.health = health;
            this.speed = speed;
            this.attack = attack;
            this.defense = defense;
            this.range = range;
        }
    }
}
