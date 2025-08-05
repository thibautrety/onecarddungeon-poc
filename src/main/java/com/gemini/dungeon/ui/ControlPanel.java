package com.gemini.dungeon.ui;

import javax.swing.JPanel;
import javax.swing.JButton;
import javax.swing.JLabel;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import com.gemini.dungeon.GameController;
import com.gemini.dungeon.GameState;

public class ControlPanel extends JPanel {
    private GameController controller;
    private JLabel turnLabel;
    private JLabel gameStateLabel;
    private JLabel playerStatsLabel;
    private JButton nextTurnButton;
    private JButton rollDiceButton;

    public ControlPanel(GameController controller) {
        this.controller = controller;

        turnLabel = new JLabel("Turn: 1");
        gameStateLabel = new JLabel("State: ENERGY_PHASE");
        playerStatsLabel = new JLabel("HP: 6 | Atk: 1 | Def: 1");
        
        rollDiceButton = new JButton("Roll Energy Dice");
        rollDiceButton.addActionListener(e -> {
            if (controller.getGameState() == GameState.ENERGY_PHASE) {
                controller.rollEnergyDice();
                update();
            }
        });

        nextTurnButton = new JButton("End Turn");
        nextTurnButton.addActionListener(e -> {
            if (controller.getGameState() == GameState.PLAYER_TURN) {
                controller.nextTurn();
                update();
            }
        });

        add(turnLabel);
        add(gameStateLabel);
        add(playerStatsLabel);
        add(rollDiceButton);
        add(nextTurnButton);
    }

    public void update() {
        turnLabel.setText("Turn: " + controller.getTurn());
        gameStateLabel.setText("State: " + controller.getGameState().toString());
        playerStatsLabel.setText("HP: " + controller.getPlayer().getHealth() + 
                                 " | Atk: " + controller.getTotalAttack() + 
                                 " | Def: " + controller.getTotalDefense());
        
        rollDiceButton.setEnabled(controller.getGameState() == GameState.ENERGY_PHASE);
        nextTurnButton.setEnabled(controller.getGameState() == GameState.PLAYER_TURN);
    }
}
