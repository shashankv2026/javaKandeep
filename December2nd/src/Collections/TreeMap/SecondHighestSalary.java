package Collections.TreeMap;
import java.util.*;
public class SecondHighestSalary {

	public static void main(String[] args) {
		
		TreeMap<Double,String> tm = new TreeMap<>();
		
		tm.put(15987.60,"shashank");
		tm.put(32000.00, "ramesh");
		tm.put(55000.60, "suresh");
		tm.put(44345.00, "venky");
		tm.put(25890.40, "rupesh");
		
		double secondlargest = tm.lowerKey(tm.lastKey());
		System.out.println("The Second Highest Salary is: " + secondlargest);

	}

}
