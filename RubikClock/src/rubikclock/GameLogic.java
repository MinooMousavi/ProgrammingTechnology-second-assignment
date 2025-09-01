/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package rubikclock;

/***
 * GameLogic handles the core functionality and game state.
 */
public class GameLogic {
    private final ClockUnit[][] clocks = new ClockUnit[3][3];
    private int moveCount;

    /***
     * Constructor initializes the game grid with random clock states.
     */
    public GameLogic() {
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                clocks[i][j] = new ClockUnit();
            }
        }
        moveCount = 0;
    }

    /***
     * Retrieves a clock from the grid based on its position.
     * @param x row index.
     * @param y column index.
     * @return the clock at the given position.
     */
    public ClockUnit getClock(int x, int y) {
        return clocks[x][y];
    }

    /***
     * Activates a button and updates the respective clocks.
     * @param row the row index of the button.
     * @param col the column index of the button.
     */
    public void pressButton(int row, int col) {
    moveCount++;
    for (int i = row; i < row + 2 && i < 3; i++) {
        for (int j = col; j < col + 2 && j < 3; j++) {
            clocks[i][j].advanceHour();
        }
    }
}


    /***
     * Verifies whether all clocks show "12".
     * @return true if the game is complete, otherwise false.
     */
    public boolean checkWin() {
        for (ClockUnit[] row : clocks) {
            for (ClockUnit clock : row) {
                if (clock.getHour() != 12) {
                    return false;
                }
            }
        }
        return true;
    }

    /***
     * Resets the game state to its initial configuration.
     */
    public void resetGame() {
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                clocks[i][j] = new ClockUnit();
            }
        }
        moveCount = 0;
    }

    /***
     * Returns the number of moves made by the player.
     * @return the move count.
     */
    public int getMoveCount() {
        return moveCount;
    }
}


