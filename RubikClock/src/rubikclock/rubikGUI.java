
package rubikclock;
import javax.swing.*;
import java.awt.*;
 class RubikGUI {
    private JFrame frame;
    private final JButton[][] buttons = new JButton[2][2];
    private final JLabel[][] clockTime = new JLabel[3][3];
    private final JLabel timerLabel = new JLabel("Time: 0:00", SwingConstants.CENTER);
    private final JLabel playerLabel = new JLabel("", SwingConstants.CENTER);
    private final GameLogic gameLogic;

    public RubikGUI(GameLogic gameLogic, String playerName) {
        this.gameLogic = gameLogic;
        initializeInterface(playerName);
        frame.setVisible(true);
    }

    private void initializeInterface(String playerName) {
        int buttonRow = 0;
        int buttonCol = 0;

        buttons[0][0] = new JButton("Button 1");
        buttons[0][1] = new JButton("Button 2");
        buttons[1][0] = new JButton("Button 3");
        buttons[1][1] = new JButton("Button 4");

        frame = new JFrame("Rubik Clock Game");
        frame.setSize(300, 300);
        frame.setLayout(new BorderLayout());
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JPanel gridPanel = new JPanel(new GridLayout(3, 3));

        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                JPanel panel = new JPanel(new BorderLayout());
                clockTime[i][j] = new JLabel(String.valueOf(gameLogic.getClock(i, j).getHour()), SwingConstants.CENTER);
                panel.add(clockTime[i][j], BorderLayout.CENTER);

                if ((i == 0 && j == 0) || (i == 0 && j == 2) || (i == 2 && j == 0) || (i == 2 && j == 2)) {
                    panel.add(buttons[buttonRow][buttonCol], BorderLayout.SOUTH);
                    buttonCol++;
                    if (buttonCol == 2) {
                        buttonCol = 0;
                        buttonRow++;
                    }
                }
                gridPanel.add(panel);
            }
        }

        playerLabel.setText("Player: " + playerName);
        playerLabel.setFont(new Font("Tahoma", Font.BOLD, 16));
        timerLabel.setFont(new Font("Tahoma", Font.BOLD, 16));

        JPanel topPanel = new JPanel(new GridLayout(2, 1));
        topPanel.add(playerLabel);
        topPanel.add(timerLabel);

        frame.add(topPanel, BorderLayout.NORTH);
        frame.add(gridPanel, BorderLayout.CENTER);
    }

    public JButton getButton(int row, int col) {
        return buttons[row][col];
    }

    public JFrame getFrame() {
        return frame;
    }

    public void refreshClockDisplay() {
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                clockTime[i][j].setText(String.valueOf(gameLogic.getClock(i, j).getHour()));
            }
        }
    }

    public void updateTimerDisplay(int secondsElapsed) {
        int minutes = secondsElapsed / 60;
        int seconds = secondsElapsed % 60;
        timerLabel.setText(String.format("Time: %d:%02d", minutes, seconds));
    }
}
