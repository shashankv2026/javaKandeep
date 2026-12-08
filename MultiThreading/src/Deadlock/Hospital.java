package Deadlock;

public class Hospital {
	
	public static final Object doctor = new Object();
    public static final Object bed = new Object();

	public static void main(String[] args) {
		Patient1 p1 = new Patient1();
        Patient2 p2 = new Patient2();

        p1.start();
        p2.start();

	}

}
