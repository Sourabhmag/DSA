package math;

/**
 * @author smagdum
 * Problem - https://leetcode.com/problems/four-divisors/
 */
public class FourDivisors {
	public int sumFourDivisors(int[] nums) {
		int n = nums.length;
		int masterSum = 0;
		for (int j = 0; j < n; j++) {
			int sum = 0;
			int count = 0;
			int num = nums[j];
			for (int i = 1; i <= Math.sqrt(num); i++) {
				if (num % i == 0) {
					int a = num / i;
					if (i == a) {
						count++;
						sum += i;
					} else {
						count += 2;
						sum += i;
						sum += num / i;
					}
				}
			}
			if (count == 4) {
				masterSum += sum;
			}
		}
		return masterSum;
	}
}
