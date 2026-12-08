package CountdownLatch;

import java.util.concurrent.CountDownLatch;

public class Main {

	public static void main(String[] args) {
		
		CountDownLatch latch = new CountDownLatch(3);
		
		for(int i=1; i<=3; i++) {
			final int id = i;
			
			new Thread(() -> {
				try {
					System.out.println(id + " is started.");
					Thread.sleep(500);
					System.out.println(id + " is completed.");
				}catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
				finally {
					latch.countDown();
				}
			}).start();
		}
		
		try {
			latch.await();
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		System.out.println("All tasks completed");
		
	}

}
