/*
 * Students:
 * Ilan Lashinker - 324946839
 * Darii Sandalov - 345975858
 */
package XO;

public abstract class Player implements Runnable {

    protected PlayerType playerType;
    protected Game game;

    public Player(PlayerType playerType, Game game) {
        this.playerType = playerType;
        this.game = game;
    }

    public PlayerType getPlayerType() {
        return playerType;
    }

    @Override
    public abstract void run();
}
