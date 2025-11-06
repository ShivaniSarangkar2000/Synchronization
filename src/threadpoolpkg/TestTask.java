package threadpoolpkg;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

import syncronizedpkg.Bank;

public class TestTask {

	public static void main(String[] args) {
		
		ExecutorService executors = Executors.newFixedThreadPool(3);
		ExecutorService executors2 = Executors.newFixedThreadPool(5);
		
		for(int i=0; i<10; i++) {
			
		Runnable r1 = new Task();

		executors.execute(r1);
		executors2.execute(r1);
		
	}
		executors.shutdown();
	}
}
