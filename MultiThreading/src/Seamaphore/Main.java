package Seamaphore;

import java.util.concurrent.Semaphore;

public class Main {

	static Semaphore s = new Semaphore(3);
	public static void main(String[] args) {
	
		for(int i=0; i<=5;i++) {
			final int carNum = i;
			
			Thread car = new Thread(() -> {
				
				boolean acquired = false;
				
				try {
					System.out.println( carNum + " car is waiting");
					
					s.acquire();
					acquired = true;
					
					System.out.println( carNum + " car enterd parking");
					
					Thread.sleep(1000);
					System.out.println();
					
				}
				catch (InterruptedException e) {

                    Thread.currentThread().interrupt();

                } 
				finally {
					if(acquired) {
						s.release();
						System.out.println( carNum + " car left parking");
					}
				}
			});
			
			car.start();
		}

	}

}
