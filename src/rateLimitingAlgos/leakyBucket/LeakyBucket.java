package rateLimitingAlgos.leakyBucket;

public class LeakyBucket {
	private final double leakPerSec;
	private final int capacity;
	private double water;
	private long lastLeak;
	
	
	public LeakyBucket(double leakPerSec, int capacity) {
		this.leakPerSec = leakPerSec;
		this.capacity = capacity;
		this.lastLeak = System.currentTimeMillis();
		this.water = 0;
	}
	
	public synchronized boolean isAllow() {
		leak();
		
		if(water < capacity) {
			water++;
			return true;
		}
		return false;
	}
	
	private void leak() {
		long now = System.currentTimeMillis();
		
		double timeElapsed = (now - lastLeak)/1000.0;
		water = Math.max(0, water - timeElapsed * leakPerSec);
		lastLeak = now;
	}
}
