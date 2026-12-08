package Collections.TreeSet;
import java.util.*;
public class SamllestElement {

	public static void main(String[] args) {
		
		TreeSet<Integer> set = new TreeSet<>();

		set.add(50);
		set.add(10);
		set.add(30);
		set.add(20);
		set.add(40);

		System.out.println("smallest: " + set.first());

	}

}
