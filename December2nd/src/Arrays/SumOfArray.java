package Arrays;

public class SumOfArray {

	public static void main(String[] args) {
		
		int arr[] = {11, 35, 4, 60, 50};

        int sum = 0;

        for (int i = 0; i < arr.length; i++) {
            sum = sum + arr[i];
        }
        
        System.out.println("sum of array: " + sum);
	}

}
