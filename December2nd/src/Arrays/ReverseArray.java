package Arrays;
import java.util.*;
public class ReverseArray {

	public static void main(String[] args) {
		int arr[] = {10, 20, 30, 40, 50};

        int i = 0;
        int j = arr.length - 1;

        while (i < j) {

            int temp = arr[i];
            arr[i] = arr[j];
            arr[j] = temp;

            i++;
            j--;
        }

        System.out.println("array reverse: " + Arrays.toString(arr));
	}

}
