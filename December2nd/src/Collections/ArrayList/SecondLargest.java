package Collections.ArrayList;
import java.util.*;
public class SecondLargest {

	public static void main(String[] args) {
		ArrayList<Integer> al = new ArrayList<>();
        al.add(10);
        al.add(30);
        al.add(80);
        al.add(20);
        al.add(60);

        int large = Integer.MIN_VALUE;
        int secondlarge = Integer.MIN_VALUE;

        for (int x : al) {
            if (x > large) {
                secondlarge = large;
                large = x;
            } 
            else if (x > secondlarge && x != large) {
                secondlarge = x;
            }
        }

        System.out.println("second largest: " + secondlarge);
	}

}
