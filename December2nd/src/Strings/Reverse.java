package Strings;

public class Reverse {

	public static void main(String[] args) {
		String s = new String("hello");
		String rev = "";
		
		for(int i=s.length()-1; i>=0; i--) {
			rev += s.charAt(i);
		}
		
		System.out.println("original String: " + s);
        System.out.println("reversed String: " + rev);
	}

}
