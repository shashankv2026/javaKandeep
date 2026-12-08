package AtomicIntegerandVolatile;

import java.util.concurrent.atomic.AtomicInteger;

class Counter {
	 
	 AtomicInteger count = new AtomicInteger(0);
	 
	 public void increment() {
	        count.incrementAndGet();
	    }

	    public int getCount() {
	        return count.get();
	    }
 }

public class Main {

	
	public static void main(String[] args)
	{

        Counter counter = new Counter();

        Thread t1 = new Thread(() -> {
            for (int i = 0; i < 1000; i++) {
                counter.increment();
            }
        });

        Thread t2 = new Thread(() -> {
            for (int i = 0; i < 1000; i++) {
                counter.increment();
            }
        });

        t1.start();
        t2.start();

        try {
			t1.join();
	        t2.join();
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

        System.out.println(counter.getCount());
    }

}
