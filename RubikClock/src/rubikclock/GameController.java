
package rubikclock;
import javax.swing.*;

/***
 * The GameController class is associated with both the GameLogic (Model) and GameInterface (GUI).
 */
public class GameController {
    private final RubikGUI gui;
    private final GameLogic logic;

    /***
     * Constructor links the controller with the logic and GUI components.
     * @param logic handles game state and logic.
     * @param gui. having the picture representation of the software.
     */
    public GameController(GameLogic logic, RubikGUI gui) {
        this.logic = logic;
        this.gui = gui;
        addListenerAction();
    }

    /***
     * Attaches action listeners to buttons for game interactions.
     */
   private void addListenerAction() {
    for (int i = 0; i < 2; i++) {
        for (int j = 0; j < 2; j++) {
            int buttonRow = i;
            int buttonCol = j;
            JButton button = gui.getButton(buttonRow, buttonCol); // Ensure button exists
            if (button != null) {
                button.addActionListener(e -> {
                    logic.pressButton(buttonRow, buttonCol);
                    gui.refreshClockDisplay();
                    if (logic.checkWin()) {
                        JOptionPane.showMessageDialog(gui.getFrame(),
                                "Congratulations! Steps taken: " + logic.getMoveCount(),
                                "Finished Game",
                                JOptionPane.INFORMATION_MESSAGE);
                        logic.resetGame();
                        gui.refreshClockDisplay();
                    }
                });
            }
        }
    }
}

}
