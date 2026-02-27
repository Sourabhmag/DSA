package rateLimitingAlgos.slidingWindowLog;

import java.util.LinkedList;
import java.util.Queue;

public class SlidingWindowLog {
	private final long windowSize;
	private final long maxCount;
	private final Queue<Long> queue;

	public SlidingWindowLog(long maxCount, long windowSize) {
		this.windowSize = windowSize;
		this.maxCount = maxCount;
		this.queue = new LinkedList<Long>();
	}

	public synchronized boolean allowRequest() {
		long currentTime = System.currentTimeMillis();

		while ((!queue.isEmpty()) && currentTime - queue.peek() >= windowSize) {
			queue.poll();
		}

		if (queue.size() < maxCount) {
			queue.offer(currentTime);
			return true;
		}
		return false;
	}
}
