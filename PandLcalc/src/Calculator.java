import java.util.*;
public class Calculator {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter the buy Price:");
		double buy = sc.nextDouble();
		System.out.println("Enter the quantity:");
		double quant = sc.nextDouble();
		System.out.println("Enter the sell price:");
		double sell = sc.nextDouble();
		System.out.println("Enter the brokerage and other charges:");
		double extra = sc.nextDouble();
		
		double totalBuy = buy*quant;
		double totalSell = sell*quant;
		double diff = totalSell-totalBuy;
		System.out.println();
		
		System.out.println("Buy Value: " + totalBuy);
		System.out.println("Sell Value: " + totalSell);
		System.out.println("Gross P&L: " + diff);
		if(diff>=0) {
			System.out.println("Net P&L: " + (diff - extra));
		}
		else {
			System.out.println("Net P&L: " + (diff + extra));
		}
		   
		
		if(diff>0) {
			System.out.println("Profit");
		}
		else if(diff<0) {
			System.out.println("Loss");
		}
		else {
			System.out.println("Neither Profit Nor Loss");
		}
	}

}
