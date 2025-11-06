package syncronizedpkg;

public class Bank implements Runnable {

	public static int balance = 1000;

	@Override
	public void run() {
		for (int i = 0; i < 5; i++) {
			try {
				this.payNow(200);
			} catch (InterruptedException e) {
				e.printStackTrace();
			}
		}
	}

	private synchronized void payNow(int amt) throws InterruptedException {
		if (amt <= balance) {
			System.out.println(Thread.currentThread().getName());
			balance -= amt;
			System.out.println("Balance =" + balance);
		} else {
			System.out.println("Insufficient balance");
		}
		for (int i = 0; i <= 0; i++) {
			System.out.println("Shivani");
		}
	}
}
