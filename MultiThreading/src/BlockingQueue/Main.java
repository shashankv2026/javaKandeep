package BlockingQueue;

import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;

public class Main {

	public static void main(String[] args) {
		
		BlockingQueue<Integer> queue = new ArrayBlockingQueue<>(1);
		
		Producer produce = new Producer(queue);
		Consumer consume = new Consumer(queue);
		
		produce.start();
		consume.start();
	}

}
