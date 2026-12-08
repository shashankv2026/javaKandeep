package RaceCondition;

public class Main {

	public static void main(String[] args) {
		
		Counter c = new Counter();
		
		Threads t1 = new Threads(c);
		Threads t2 = new Threads(c);
		
		t1.start();
		t2.start();
		
		try {
			t1.join();
			t2.join();
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		System.out.println("After completion");
		c.getCount();

	}

}
