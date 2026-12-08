package com.arraylist;

public class Pool implements Runnable{
	
	int a;
	
	
	public Pool(int a) {
		super();
		this.a = a;
	}


	public void run() {
		System.out.println(Thread.currentThread().getName() +" " +  a);
	}

}
