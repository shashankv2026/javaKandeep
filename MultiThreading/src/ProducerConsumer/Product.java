package ProducerConsumer;

public class Product {
	
	private int volume;
	private boolean aval = false;
	
	
	public synchronized void produce(int val) throws InterruptedException  {
		
		while(aval) {
			wait();
		}
		
		volume = val;
		
		System.out.println("Produced: " + volume);
		aval = true;
		notifyAll();
		
	}
	
	public synchronized void consume() throws InterruptedException {
		
		while(!aval) {
			wait();
		}
		
		System.out.println("Consumed " + volume);
		aval = false;
		notifyAll();
	}

}
