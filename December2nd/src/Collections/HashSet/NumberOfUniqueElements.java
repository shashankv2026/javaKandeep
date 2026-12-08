package Collections.HashSet;
import java.util.*;
public class NumberOfUniqueElements {

	public static void main(String[] args) {
		int[] arr = {10, 20, 10, 30, 40, 20, 50};

        HashSet<Integer> hs = new HashSet<>();

        for (int n : arr) {
            hs.add(n);
        }

        System.out.println("number of unique elements: " + hs.size());
        System.out.println("elements: " + hs);
	}

}
