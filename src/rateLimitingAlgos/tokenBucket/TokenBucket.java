package rateLimitingAlgos.tokenBucket;

public class TokenBucket {
	private final int tokensPerSec;
	private final int bucketCapacity;
	private double tokensInBucket;
	private long lastTime;
	
	public TokenBucket(int tokensPerSec, int bucketCapacity) {
		this.tokensPerSec = tokensPerSec;
		this.bucketCapacity = bucketCapacity;
		this.tokensInBucket = bucketCapacity;
		this.lastTime = System.currentTimeMillis();
	}
	
	public synchronized boolean isAllow() {
		fillTokens();
		
		if(tokensInBucket > 0) {
			tokensInBucket--;
			return true;
		}
		return false;
	}
	
	private void fillTokens() {
		long now = System.currentTimeMillis();
		
		double timeElapsed = (now - lastTime) / 1000.0;
		tokensInBucket = Math.min(bucketCapacity, tokensInBucket + timeElapsed * tokensPerSec);
		lastTime = now;
	}
}
