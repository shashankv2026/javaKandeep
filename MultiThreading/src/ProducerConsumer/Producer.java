package ProducerConsumer;

public class Producer extends Thread{

	private Product product;
	
	public Producer(Product product) {
		this.product=product;
	}
	
	@Override
	public void run() {
		for(int i=1; i<=5;i++) {
			try {
				product.produce(i);
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
	}
}
