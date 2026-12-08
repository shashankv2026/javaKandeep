package ReentrantLocks;

public class Main {

	public static void main(String[] args) {
		
		Counter c = new Counter();
		
		Thread t1 = new Thread(() -> c.increment(),"first");
		Thread t2 = new Thread(() -> c.increment(),"second");
		Thread t3 = new Thread(() -> c.increment(),"third");

		t1.start();
		t2.start();
		t3.start();
		
		try {
			t1.join();
			t2.join();
			t3.join();
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		c.getCount();
	}

}
