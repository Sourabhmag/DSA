package math;

import java.util.Arrays;

/**
 * @author smagdum 
 * Problem - https://leetcode.com/problems/count-primes/
 * Count prime number of n
 * eg n=15 result = 6
 * explanation - 2, 3, 5, 7, 11, 13 total = 6
 * Video - 24
 */
public class SieveOfEratosthenes {
	public int countPrimes(int n) {

		if (n < 2) {
			return 0;
		}
		boolean isPrime[] = new boolean[n];
		Arrays.fill(isPrime, true);

		isPrime[0] = false;
		isPrime[1] = false;
		int cnt = 0;
		for (int i = 2; i * i < n; i++) {
			if (isPrime[i]) {
				for (int j = 2 * i; j < n; j += i) {
					isPrime[j] = false;
				}
			}
		}

		for (boolean prime : isPrime) {
			if (prime) {
				cnt++;
			}
		}
		return cnt;
	}
}
