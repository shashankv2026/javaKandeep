package ReentrantLocks;

import java.util.concurrent.locks.ReentrantLock;

public class Counter {
	
	private int count;
	static ReentrantLock lock = new ReentrantLock();
	
	void increment() {
		lock.lock();
		try {
			System.out.println(Thread.currentThread().getName() +" accquirred lock");
			for(int i=0;i<20;i++) {
				count++;
			}
		}
		finally {
			lock.unlock();
			System.out.println(Thread.currentThread().getName()+ " realeased lock");
		}
	}
	
	void getCount() {
		System.out.println(count);
	}

}
