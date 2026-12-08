package Collections.ArrayList;
import java.util.*;
public class RemoveDuplicates {

	public static void main(String[] args) {
		
		ArrayList<Integer> al = new ArrayList<>();
        al.add(10);
        al.add(20);
        al.add(10);
        al.add(30);
        al.add(20);
        
        LinkedHashSet<Integer> unique = new LinkedHashSet<>();
        for(int x: al) {
        	unique.add(x);
        }

        System.out.println(unique);
	}

}
