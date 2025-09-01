/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package rubikclock;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class RubikMain {
    public static void main(String[] args) {
        // Asking for the player's name
        String playerName = JOptionPane.showInputDialog(null, "Please Enter your name:", "Player Name", JOptionPane.PLAIN_MESSAGE);
        if (playerName == null || playerName.isEmpty()) {
            playerName = "Player";
        }

        GameLogic logic = new GameLogic();
        RubikGUI gui = new RubikGUI(logic, playerName);
        GameController controller = new GameController(logic, gui);

        // Starting the timer
        TimerManager timerManager = new TimerManager(gui);
        timerManager.startTimer();
    }
}

class TimerManager {
    private final Timer timer;
    private int secondsElapsed = 0;
    private final RubikGUI gui;

    public TimerManager(RubikGUI gui) {
        this.gui = gui;
        timer = new Timer(1000, new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                secondsElapsed++;
                gui.updateTimerDisplay(secondsElapsed);

                if (secondsElapsed == 300) { // 5 minutes is our time limit
                    timer.stop();
                    int choice = JOptionPane.showConfirmDialog(gui.getFrame(),
                            "Time is up! Do you want to still continue the game?",
                            "Continue Game",
                            JOptionPane.YES_NO_OPTION);

                    if (choice == JOptionPane.YES_OPTION) {
                        secondsElapsed = 0;
                        timer.start();
                    } else {
                        gui.getFrame().dispose(); // Close the game window
                    }
                }
            }
        });
    }

    public void startTimer() {
        timer.start();
    }

    public void stopTimer() {
        timer.stop();
    }
}


