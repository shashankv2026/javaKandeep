import java.util.*;
public class TrailingSL {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the entry Price: ");
		double entry = sc.nextDouble();
		System.out.println("First Stoploss: ");
		double fsl = sc.nextDouble();
		
		double sl = entry - fsl;
		
		double max = entry;
		
		System.out.println("Enter 5 price values :");
		Double arr[] = new Double[5];
		for(int i=0;i<5;i++) {
			arr[i] = sc.nextDouble();
			
		}
		
		
		System.out.println("PRICE  | STOPLOSS");
		for(double x : arr) {
			if(x>max) {
				max = x;
			}
			
			System.out.println(" " + x + "        " + "  " + (max-sl) );
			if((max-sl)>=x) {
				System.out.println("Order executed  at " + x);
				return;
			}
		}
	}
	

}
