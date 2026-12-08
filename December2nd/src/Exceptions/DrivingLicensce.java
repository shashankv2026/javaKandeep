package Exceptions;
import java.util.*;
public class DrivingLicensce {

	static void checkAge(int age) throws InvalidAgeException {

        if (age<18) {
            throw new InvalidAgeException("age is below 18 not eligible for licence");
        }
        else {
            System.out.println("eligible for driving licence");
        }
    }

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter your Age:");
		int age = sc.nextInt();
		try {
            if(age>0) {
            	checkAge(age);
            }
            else {
            	System.out.println("Enter valid number for age");
            }
        }
        catch (InvalidAgeException e) {
            System.out.println(e.getMessage());
        }
	}

}
