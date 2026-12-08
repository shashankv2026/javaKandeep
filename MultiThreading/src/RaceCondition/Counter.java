package RaceCondition;

public class Counter {
	
	private int count;
	
	synchronized public void increment() {
		count++;
	}
	
	public void getCount() {
		System.out.println(count);
	}

}
