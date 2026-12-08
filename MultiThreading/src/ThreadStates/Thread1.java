package ThreadStates;

public class Thread1 extends Thread{
	
	public void run() {
		
		for(int i=0;i<5;i++) {
			System.out.println(i);
			
			try {
				Thread.sleep(100);
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
	}
}
