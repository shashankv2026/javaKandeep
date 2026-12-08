package BlockingQueue;

import java.util.concurrent.BlockingQueue;


public class Producer extends Thread{
	
private BlockingQueue<Integer> queue;
	
	public Producer(BlockingQueue<Integer> queue) {
		this.queue=queue;
	}
	
	@Override
	public void run() {
		for(int i=1; i<=5;i++) {
			try {
				queue.put(i);
				System.out.println("produced: " + i);
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
	}
}
