package Deadlock;

public class Patient1 extends Thread{
	
	public void run() {
		
		synchronized (Hospital.bed) {

            System.out.println("Patient 1 acquired Bed");

            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                return;
            }

            System.out.println("Patient 1 waiting for Doctor");

            synchronized (Hospital.doctor) {

                System.out.println("Patient 1 acquired Doctor");

                System.out.println("Patient 1 checkup completed");
            }
        }
    }
	
}
