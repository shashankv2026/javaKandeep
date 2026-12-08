package ThreadStates;

public class Main {

	public static void main(String[] args) {
		
		Thread1 t1 = new Thread1();
		Thread t2 = new Thread(new Thread2());
		
		System.out.println("Thread 1: " + t1.getState());
		System.out.println("Thread 2: " + t2.getState());
		
		t1.start();
		System.out.println("Thread 1: " + t1.getState());
		System.out.println("Thread 2: " + t2.getState());
		t2.start();
		
		for (int i = 0; i < 10; i++) {

            System.out.println("Thread 1: " + t1.getState());
            System.out.println("Thread 2: " + t2.getState());

        }
		
		try {
			t1.join();
			t2.join();
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		System.out.println("Thread 1: " + t1.getState());
		System.out.println("Thread 2: " + t2.getState());
	}

}
