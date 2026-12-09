/*
 * Students:
 * Ilan Lashinker - 324946839
 * Darii Sandalov - 345975858
 */
package XO;

import java.util.*;


public class UserPlayer extends Player {

    private Scanner sc = new Scanner(System.in);

    public UserPlayer(PlayerType playerType, Game game) {
        super(playerType, game);
    }

    @Override
    public void run() {
        while (!game.isGameOver()) {
            try {
                Thread.sleep(100);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
            synchronized (game) {
                if (game.isGameOver()) {
                    break;
                }
                if (game.getTurn() == playerType) {
                    List<Cell> freecells = game.getFreeCells();
                    if (freecells.isEmpty()) {
                        game.setGameOver();
                        break;
                    } else {
                        int row, col;

                        do {
                            System.out.println("Enter row and column (0-4):");
                            row = sc.nextInt();
                            col = sc.nextInt();
                        } while (!game.makeMove(row, col, playerType));
                        game.printBoard();
                        if (game.gameCheck()) {
                            game.setGameOver();
                        } else {
                            game.switchTurn();
                        }
                    }
                }
            }

        }
    }
}
