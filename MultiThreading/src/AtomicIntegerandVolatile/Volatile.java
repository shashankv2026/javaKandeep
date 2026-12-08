package AtomicIntegerandVolatile;


class Shared {
	volatile boolean val = true;
}
public class Volatile {
	
	public static void main(String[] args) {
		
		Shared s = new Shared();
		
		Thread t1 = new Thread(() -> {
			while(s.val) {
				System.out.println("still running...");
			}
			
			System.out.println("Thread Stopped");
		});
		
		t1.start();
		
		try {
			Thread.sleep(1000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		s.val = false;
		 System.out.println("main thread changed running to false");
		
	}
}
