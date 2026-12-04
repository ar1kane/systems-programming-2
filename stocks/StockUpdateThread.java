/*
 * Students:
 * Ilan Lashinker - 324946839
 * Darii Sandalov - 345975858
 */
package stocks;

import stocks.StockServer.Stock;
import java.util.Random;

public class StockUpdateThread implements Runnable {
    private StockServer st;
    private Random rand = new Random();

    public StockUpdateThread(StockServer st) {
        this.st = st;
    }


    @Override
    public void run() {
        for (int i = 0; i < 10; i++) {
            int random = rand.nextInt(100, 501);
            st.UpdateStock(Stock.MICROSOFT, random);

            random = rand.nextInt(100, 501);
            st.UpdateStock(Stock.APPLE, random);

            random = rand.nextInt(100, 501);
            st.UpdateStock(Stock.GOOGLE, random);

            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }

    }
}
