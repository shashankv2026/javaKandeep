package Collections.HashMap;
import java.util.*;
public class FrequencyOfLetters {

	public static void main(String[] args) {
		String s = "Java Programming";
		
		HashMap<Character,Integer> freq = new HashMap<>();
		
		for(int i=0; i<s.length();i++) {
			char x = s.charAt(i);
			if(Character.isLetter(x)) {
				freq.put(x, freq.getOrDefault(x, 0)+1);
			}
		}
		
		for(char x: freq.keySet()) {
			System.out.println(x +": " + freq.get(x));
		}
	}

}
