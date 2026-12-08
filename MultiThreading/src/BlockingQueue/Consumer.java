package BlockingQueue;

import java.util.concurrent.BlockingQueue;

public class Consumer extends Thread{
private BlockingQueue<Integer> queue;
	
	public Consumer(BlockingQueue<Integer> queue) {
		this.queue = queue;
	}


	public void run() {
		for(int i=1;i<=5;i++) {
			try {
				int val  = queue.take();
				System.out.println("Consumed : " + val);
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
	}

}
