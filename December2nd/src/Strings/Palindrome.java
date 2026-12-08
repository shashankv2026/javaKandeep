package Strings;

public class Palindrome {

	public static void main(String[] args) {
		String s = new String("hello");
		String rev = "";
		
		for(int i=s.length()-1; i>=0; i--) {
			rev += s.charAt(i);
		}
		
		if(s.equalsIgnoreCase(rev)) {
			System.out.println("The string is palindrome");
		}
		else {
			System.out.println("String is not palindrome");
		}

	}

}
