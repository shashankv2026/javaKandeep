package com.arraylist;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class Basic {

	public static void main(String[] args) {
		
		ExecutorService executor = Executors.newFixedThreadPool(2);
		
		for(int i=1;i<=10;i++) {
			executor.execute(new Pool(i));
		}
		
		executor.shutdown();
	}

}
