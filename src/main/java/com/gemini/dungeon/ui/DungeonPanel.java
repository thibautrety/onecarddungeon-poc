package com.gemini.dungeon.ui;

import javax.swing.JPanel;
import javax.swing.JOptionPane;
import java.awt.Graphics;
import java.awt.Color;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import com.gemini.dungeon.GameController;
import com.gemini.dungeon.Dungeon;
import com.gemini.dungeon.Monster;
import com.gemini.dungeon.Player;
import com.gemini.dungeon.Position;
import com.gemini.dungeon.TileType;
import com.gemini.dungeon.GameState;

public class DungeonPanel extends JPanel {
    private GameController controller;
    private ControlPanel controlPanel;
    private final int TILE_SIZE = 64;

    public DungeonPanel(GameController controller) {
        this.controller = controller;

        addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                if (controller.getGameState() != GameState.PLAYER_TURN) {
                    return;
                }

                int x = e.getX() / TILE_SIZE;
                int y = e.getY() / TILE_SIZE;
                Position clickedPos = new Position(x, y);

                Monster monster = controller.getDungeon().getMonsterAt(clickedPos);
                if (monster != null) {
                    controller.playerAttack(monster);
                } else {
                    controller.playerMove(clickedPos);
                }
                
                updateGame();
            }
        });
    }
    
    public void updateGame() {
        repaint();
        controlPanel.update();
        
        if (controller.getGameState() == GameState.LEVEL_END) {
            showLevelEndDialog();
        }
        if (controller.getGameState() == GameState.GAME_OVER) {
            JOptionPane.showMessageDialog(this, "Game Over!", "Defeat", JOptionPane.ERROR_MESSAGE);
            System.exit(0);
        }
        if (controller.getGameState() == GameState.GAME_WON) {
            JOptionPane.showMessageDialog(this, "You have won!", "Victory!", JOptionPane.INFORMATION_MESSAGE);
            System.exit(0);
        }
    }

    private void showLevelEndDialog() {
        Object[] options = {"Heal to Full", "Upgrade Skill"};
        int choice = JOptionPane.showOptionDialog(this,
                "Level Cleared! Choose your reward:",
                "Level End",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.QUESTION_MESSAGE,
                null, options, options[0]);

        if (choice == JOptionPane.YES_OPTION) {
            controller.applyLevelEndUpgrade("heal");
        } else {
            Object[] skills = {"Speed", "Attack", "Defense", "Range"};
            String skill = (String) JOptionPane.showInputDialog(this, 
                "Choose a skill to upgrade:",
                "Upgrade Skill",
                JOptionPane.PLAIN_MESSAGE,
                null,
                skills,
                "Attack");
            if (skill != null) {
                controller.applyLevelEndUpgrade(skill.toLowerCase());
            }
        }
        updateGame();
    }

    public void setControlPanel(ControlPanel controlPanel) {
        this.controlPanel = controlPanel;
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        
        Dungeon dungeon = controller.getDungeon();
        if (dungeon == null) return;

        TileType[][] layout = dungeon.getLayout();
        for (int y = 0; y < layout.length; y++) {
            for (int x = 0; x < layout[0].length; x++) {
                if (layout[y][x] == TileType.WALL) {
                    g.setColor(Color.DARK_GRAY);
                } else {
                    g.setColor(Color.LIGHT_GRAY);
                }
                g.fillRect(x * TILE_SIZE, y * TILE_SIZE, TILE_SIZE, TILE_SIZE);
                g.setColor(Color.BLACK);
                g.drawRect(x * TILE_SIZE, y * TILE_SIZE, TILE_SIZE, TILE_SIZE);
            }
        }

        g.setColor(Color.RED);
        for (Monster monster : dungeon.getMonsters()) {
            if (monster.isAlive()) {
                Position pos = monster.getPosition();
                g.fillOval(pos.getX() * TILE_SIZE + 10, pos.getY() * TILE_SIZE + 10, TILE_SIZE - 20, TILE_SIZE - 20);
            }
        }

        Player player = controller.getPlayer();
        if (player != null) {
            g.setColor(Color.GREEN);
            Position playerPos = player.getPosition();
            g.fillOval(playerPos.getX() * TILE_SIZE + 10, playerPos.getY() * TILE_SIZE + 10, TILE_SIZE - 20, TILE_SIZE - 20);
        }
    }
}
