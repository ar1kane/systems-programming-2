/*
 * Assignment 2 - Question 1
 * Students:
 * Ilan Lashinker - 324946839
 * Darii Sandalov - 345975858
 */
package stocks;
import stocks.StockServer.Stock;

public class Main {

    public static void main(String[] args) {
        StockServer st = new StockServer();

        StockReaderThread s1 = new StockReaderThread("Tami Tan", st, Stock.MICROSOFT);
        StockReaderThread s2 = new StockReaderThread("Tim Saroli", st, Stock.GOOGLE);
        StockReaderThread s3 = new StockReaderThread("Sima Dids", st, Stock.APPLE);
        StockUpdateThread su1 = new StockUpdateThread(st);
        Thread t1 = new Thread(s1);
        Thread t2 = new Thread(s2);
        Thread t3 = new Thread(s3);
        Thread t4 = new Thread(su1);

        t1.start();
        t2.start();
        t3.start();
        t4.start();
    }
}


/*
תשובות לסעיפים 2,4:

2) מאחר וכרגע לפני הוספת המתודה המעדכנת אין מתודות שצריכות לעדכן מספרים אז הדרך הטובה יותר היא:
Immutable 
כי כך כל התהליכונים יכולים לקרוא בו זמנית בלי לחסום אחד את השני, בעוד שסנכרון גורם להמתנה מיותרת בתור כשיש רק קריאות.

4)כן כי  לאחר הוספת 
StockUpdateThread 
שזה תהליכון שתפקידו לעדכן את השדות ואין אפשרות לעשות אותם סופיים אז כאן מומלץ לסנכרן כדי שמידע שעוד לא הועבר מהתהליכון שמעדכן לא יגרום למידע שגוי

*/
