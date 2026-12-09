/*
 * Students:
 * Ilan Lashinker - 324946839
 * Darii Sandalov - 345975858
 */
package XO;

import java.util.*;

public abstract class Game {

    protected PlayerType[][] gameBoard;
    private PlayerType currentTurn;
    private boolean gameOver;
    private PlayerType winner;

    public Game() {
        gameBoard = new PlayerType[5][5];
        currentTurn = PlayerType.X;
        gameOver = false;
        winner = null;
    }

    public synchronized void printBoard() {
        for (int i = 0; i < 5; i++) {
            for (int j = 0; j < 5; j++) {
                if (gameBoard[i][j] == null) {
                    System.out.print(" | " + "-" + " | ");
                } else {
                    System.out.print(" | " + gameBoard[i][j] + " | ");
                }
            }
            System.out.println();
        }
        System.out.println();
    }

    public synchronized PlayerType getTurn() {

        return currentTurn;
    }

    public synchronized List<Cell> getFreeCells() {
        ArrayList<Cell> freecells = new ArrayList<>();
        for (int i = 0; i < 5; i++) {
            for (int j = 0; j < 5; j++) {
                if (gameBoard[i][j] == null) {
                    freecells.add(new Cell(i, j));
                }
            }
        }
        return freecells;
    }

    public synchronized void switchTurn() {
        if (currentTurn == PlayerType.X) {
            currentTurn = PlayerType.O;
        } else {
            currentTurn = PlayerType.X;
        }
    }

    public synchronized boolean isGameOver() {
        return gameOver;
    }

    public synchronized boolean gameCheck() {
        for (int i = 0; i < 5; i++) {
            for (int j = 0; j < 5; j++) {
                if (gameBoard[i][j] != null && j < 2) {
                    PlayerType p = gameBoard[i][j];
                    if (p == gameBoard[i][j + 1] && p == gameBoard[i][j + 2] && p == gameBoard[i][j + 3]) {
                        winner = p;
                        return true;
                    }
                }
                if (gameBoard[i][j] != null && i < 2) {
                    PlayerType p = gameBoard[i][j];
                    if (p == gameBoard[i + 1][j] && p == gameBoard[i + 2][j] && p == gameBoard[i + 3][j]) {
                        winner = p;
                        return true;
                    }
                }
                if (gameBoard[i][j] != null && i < 2 && j < 2) {
                    PlayerType p = gameBoard[i][j];
                    if (p == gameBoard[i + 1][j + 1] && p == gameBoard[i + 2][j + 2] && p == gameBoard[i + 3][j + 3]) {
                        winner = p;
                        return true;
                    }
                }
                if (gameBoard[i][j] != null && i < 2 && j >= 3) {
                    PlayerType p = gameBoard[i][j];
                    if (p == gameBoard[i + 1][j - 1] && p == gameBoard[i + 2][j - 2] && p == gameBoard[i + 3][j - 3]) {
                        winner = p;
                        return true;
                    }

                }

            }
        }
        return false;
    }

    public synchronized void setGameOver() {
        if (gameCheck()) {
            gameOver = true;
        } else if (getFreeCells().isEmpty()) {
            System.out.println("Board is full");
            gameOver = true;
        }
    }

    public synchronized PlayerType getWinner() {
        return winner;
    }

    public synchronized boolean makeMove(int row, int col, PlayerType p) {
        if (row < 0 || row > 4 || col < 0 || col > 4) {
            System.out.println("Invalid argument");
            return false;
        } else if (gameBoard[row][col] == null) {
            gameBoard[row][col] = p;
            return true;
        } else {
            System.out.println("This cell is full");
            return false;
        }
    }

}
