package ExecutorService;

import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

public class FixedPool {

	public static void main(String[] args) {
		
		ExecutorService executor = Executors.newFixedThreadPool(2);
		
		executor.execute(() -> {
			System.out.println(Thread.currentThread().getName() + " task 1");
		});
		
		Future<Integer> future = executor.submit(()->{
			System.out.println(Thread.currentThread().getName() +" task 2");
			return 100;
		});
		
		try {
			int res = future.get();
			System.out.println(res);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (ExecutionException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		executor.execute(() -> {
			System.out.println(Thread.currentThread().getName()+" task 3");
		});
		
		

	}

}
