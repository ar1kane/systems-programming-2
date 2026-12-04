/*
 * Students:
 * Ilan Lashinker - 324946839
 * Darii Sandalov - 345975858
 */
package stocks;

import stocks.StockServer.Stock;

public class StockReaderThread implements Runnable {
    private String name;
    private StockServer st;
    private Stock stockType;

    public StockReaderThread(String name, StockServer st, Stock stockType) {
        this.name = name;
        this.st = st;
        this.stockType = stockType;
    }

    @Override
    public void run() {
        for (int i = 0; i < 10; i++) {
            String stockName;
            if(stockType == Stock.MICROSOFT){
                stockName = "Microsoft";
            }else if(stockType == Stock.APPLE){
                stockName = "Apple";
            }else{
                stockName = "Google";
            }

            System.out.println("Name: " + name + ", " + stockName + " Stock: " + st.GetStock(stockType) + " USD");

            long sleept = (long) (Math.random() * 2001) + 1000;
            try{Thread.sleep(sleept);
            } catch(InterruptedException e){
                e.printStackTrace();
            }
            
        }
    }
}
