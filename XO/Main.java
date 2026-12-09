/*
 * Students:
 * Ilan Lashinker - 324946839
 * Darii Sandalov - 345975858
 */
package XO;

import java.util.*;

public class Main {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Select game type: \n 1. AI vs AI\n 2. USER vs AI");
        int select = sc.nextInt();

        Game game = null;
        Player p1 = null;
        Player p2 = null;

        switch (select) {
            case 1:
                game = new SelfGame();
                p1 = new SelfPlayer(PlayerType.X, game);
                p2 = new SelfPlayer(PlayerType.O, game);
                break;
            case 2:
                game = new UserGame();
                System.out.println("Choose your symbol: 1. X  2. O");
                int sym = sc.nextInt();
                if (sym == 2) {
                    p1 = new UserPlayer(PlayerType.O, game);
                    p2 = new SelfPlayer(PlayerType.X, game);
                } else {
                    p1 = new UserPlayer(PlayerType.X, game);
                    p2 = new SelfPlayer(PlayerType.O, game);
                }
                break;
            default:
                System.out.println("Invalid choice!");
                return;
        }

        Thread t1 = new Thread(p1);
        Thread t2 = new Thread(p2);
        t1.start();
        t2.start();

        try {
            t1.join();
            t2.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        if (game.getWinner() != null) {
            System.out.println("The winner is: " + game.getWinner());
        } else {
            System.out.println("It's a tie!");
        }

        sc.close();
    }
}
