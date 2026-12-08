package ReadWriteLock;
import java.util.HashMap;
import java.util.concurrent.locks.ReentrantReadWriteLock;

public class Main {

	static HashMap<Integer, String> map = new HashMap<>();
	static ReentrantReadWriteLock lock = new ReentrantReadWriteLock();
	public static void main(String[] args) {
		
		map.put(1, "shashank");
		map.put(2, "ramesh");
		map.put(3, "suresh");
		map.put(4, "paresh");
		
		Thread t1 = new Thread(()-> readData(),"Reader-1");
		Thread t2= new Thread(()-> readData(),"Reader-2");
		Thread t3 = new Thread(()-> writeData(), "Writer-1");
		Thread t4 = new Thread(()-> readData(),"Reader-4");
		
		t1.start();
		t2.start();
		t3.start();
		t4.start();
		
	}
	
	static void readData() {
		lock.readLock().lock();
		
		try {
			System.out.println(Thread.currentThread().getName() + " acquried lock");
			
			
			System.out.println(Thread.currentThread().getName() + " reading map" + map);
			
			Thread.sleep(2000);
		} catch (InterruptedException e) {
			Thread.currentThread().interrupt();
		}
		finally {
			lock.readLock().unlock();
			System.out.println(Thread.currentThread().getName() + " released lock");
		}
	}
	
	static void writeData() {
		lock.writeLock().lock();
		try {
			System.out.println(Thread.currentThread().getName() + " acquried lock");
			
			map.put(4,"suresh");
			System.out.println(Thread.currentThread().getName() + " completed writing");
			
			Thread.sleep(1000);
		}catch(InterruptedException e) {
			Thread.currentThread().interrupt();
		}
		finally {
			lock.writeLock().unlock();
			System.out.println(Thread.currentThread().getName() + " released lock");
		}
	}

}
