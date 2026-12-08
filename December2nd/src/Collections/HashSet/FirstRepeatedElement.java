package Collections.HashSet;
import java.util.*;
public class FirstRepeatedElement {

	public static void main(String[] args) {
		
		int arr[] = {10, 20, 30, 40, 20, 50, 10};
		
		HashSet<Integer> hs = new HashSet<>();
		for(int x: arr) {
			if(hs.contains(x)) {
				System.out.println("The first repeated element is: " + x);
				return;
			}
			
			hs.add(x);
		}
	}

}
