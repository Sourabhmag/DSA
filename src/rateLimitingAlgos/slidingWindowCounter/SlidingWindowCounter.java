package rateLimitingAlgos.slidingWindowCounter;

import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class SlidingWindowCounter {
	private final int windowSizeInSec;
	private final int maxRequests;
	private Map<Long, Integer> window;
	
	public SlidingWindowCounter(int windowSizeInSec, int maxRequests) {
		this.maxRequests = maxRequests;
		this.windowSizeInSec = windowSizeInSec;
		window = new ConcurrentHashMap<Long, Integer>();
	}
	
	public synchronized boolean isAllow() {
		long now = System.currentTimeMillis() / 1000;
		long windowStart = now - windowSizeInSec;
		
		Iterator<Map.Entry<Long, Integer>> it = window.entrySet().iterator();
		
		while(it.hasNext()) {
			if(it.next().getKey() <= windowStart) {
				it.remove();
			}
		}
		
		int total = window.values().stream().mapToInt(Integer::intValue).sum();
		
		if(total >=  maxRequests) {
			return false;
		}
		
		window.merge(now, 1, Integer::sum);
		return true;
	}
}
