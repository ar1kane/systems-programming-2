/*
 * Students:
 * Ilan Lashinker - 324946839
 * Darii Sandalov - 345975858
 */
package stocks;

import java.security.InvalidParameterException;

public class StockServer {
	
	private int microsoftValue = 220;
	private int appleValue = 110;
	private int googleValue = 1512;
	
	public enum Stock {
		MICROSOFT,
		APPLE,
		GOOGLE
	}	
	
	public synchronized int GetStock(Stock stock) {
		switch(stock) {
		case MICROSOFT:
			return microsoftValue;
		case APPLE:
			return appleValue;
		case GOOGLE:
			return googleValue;
		default:
			throw new InvalidParameterException("no such stock type");
		}
	}
	public synchronized void UpdateStock(Stock stock, int value){
		if(stock == Stock.MICROSOFT){
			microsoftValue = value;
		}else if( stock == Stock.APPLE){
			appleValue = value;
		}else{
			googleValue = value;
		}
	}


}
