package ProducerConsumer;

public class Consumer extends Thread{
	
	private Product product;
	
	public Consumer(Product product) {
		this.product = product;
	}



	public void run() {
		for(int i=1;i<=5;i++) {
			try {
				product.consume();
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
	}

}
