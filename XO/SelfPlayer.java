/*
 * Students:
 * Ilan Lashinker - 324946839
 * Darii Sandalov - 345975858
 */
package XO;

import java.util.*;


public class SelfPlayer extends Player {
    private Random rand = new Random();

    public SelfPlayer(PlayerType playerType, Game game) {
        super(playerType, game);
    }

    @Override
    public void run() {
        while (!game.isGameOver()) {
            try {
                Thread.sleep(500);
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
                        Cell c = freecells.get(rand.nextInt(freecells.size()));
                        game.makeMove(c.getRow(), c.getCol(), playerType);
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
