package com.gemini.dungeon.ui;

import javax.swing.JFrame;
import java.awt.BorderLayout;
import com.gemini.dungeon.GameController;

public class GameFrame extends JFrame {
    private GameController controller;
    private DungeonPanel dungeonPanel;
    private ControlPanel controlPanel;

    public GameFrame() {
        this.controller = new GameController();
        
        setTitle("One Card Dungeon");
        setSize(800, 700); // Increased height for control panel
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());
        
        dungeonPanel = new DungeonPanel(controller);
        controlPanel = new ControlPanel(controller);
        
        add(dungeonPanel, BorderLayout.CENTER);
        add(controlPanel, BorderLayout.SOUTH);
        
        // Link panels so they can update each other
        dungeonPanel.setControlPanel(controlPanel);

        controller.initGame(com.gemini.dungeon.CharacterClass.WIZARD);
        
        // Initial update
        controlPanel.update();

        setVisible(true);
    }
}
