package rateLimitingAlgos.fixedWindowCounter;

public class Main {
	public static void main(String[] args) throws InterruptedException {
		FixedWindow fixerWindowCounter = new FixedWindow(3000, 10);
		for (int i = 1; i < 12; i++) {
			System.out.println("i = " + i + ", isAllowed = " + fixerWindowCounter.allowRequest());
		}
		
		Thread.sleep(3500);

        System.out.println("After window reset:");
        System.out.println(fixerWindowCounter.allowRequest());
	}
}
