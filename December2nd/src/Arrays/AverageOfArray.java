package Arrays;

public class AverageOfArray {
	
	public static void main(String[] args) {
		
		int sum = 0;
		int nums[] = {20, 30, 25, 35, -16, 60, -100};
		int n = nums.length;
		
		for(int i=0; i<n; i++) {
			
			sum += nums[i];
		}
		
		double avg = sum/n;
		System.out.println("Average: " + avg);
	}

}
