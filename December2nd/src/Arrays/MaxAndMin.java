package Arrays;

public class MaxAndMin {

	public static void main(String[] args) {
		
		int arr[] = {20, 30, 25, 35, -16, 60, -100};
        int max = arr[0];
        int min = arr[0];

        for (int i = 1; i < arr.length; i++) {

            if (arr[i] > max) {
                max = arr[i];
            }
            if (arr[i] < min) {
                min = arr[i];
            }
        }

        System.out.println("maximum: " + max);
        System.out.println("minimum: " + min);

	}

}
