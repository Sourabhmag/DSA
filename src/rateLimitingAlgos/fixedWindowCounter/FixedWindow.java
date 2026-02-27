package rateLimitingAlgos.fixedWindowCounter;

public class FixedWindow {
	private final long windowSize;
	private final long maxCount;

	private long count;
	private long startTime;

	public FixedWindow(long windowSize, long maxCount) {
		this.windowSize = windowSize;
		this.maxCount = maxCount;
		this.count = 0;
		this.startTime = System.currentTimeMillis();
	}

	public synchronized boolean allowRequest() {
		long currentTime = System.currentTimeMillis();

		if (currentTime - startTime >= windowSize) {
			startTime = currentTime;
			count = 0;
		}

		if (count < maxCount) {
			count++;
			return true;
		}
		return false;
	}

}
