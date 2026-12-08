package Arrays;
import java.util.*;
public class Sorting {

	public static void main(String[] args) {
		
		int nums[] = {32, 40, 13, 3, 25, 78};
        for (int i = 0; i < nums.length - 1; i++) {
            for (int j = 0; j < nums.length - 1 - i; j++) {
            	
                if (nums[j] > nums[j + 1]) {
                    int temp = nums[j];
                    nums[j] = nums[j + 1];
                    nums[j + 1] = temp;
                }
            }
        }

        System.out.println("sorted numbers array:");
        System.out.println(Arrays.toString(nums));
        System.out.println();


   
        String names[] = {"shashank", "ramesh", "suresh", "venky", "adithya"};

        for (int i = 0; i < names.length - 1; i++) {
            for (int j = 0; j < names.length - 1 - i; j++) {

                if (names[j].compareTo(names[j + 1]) > 0) {
                    String temp = names[j];
                    names[j] = names[j + 1];
                    names[j + 1] = temp;
                }
            }
        }

        System.out.println("sorted string array:");
        System.out.println(Arrays.toString(names));

	}

}
