package RaceCondition;

public class Threads extends Thread{
	
	Counter count;
	
	Threads(Counter count){
		this.count = count;
	}
	
	@Override
	public void run() {
		for(int i=0;i<1000000;i++) {
			count.increment();
		}
	}
}
