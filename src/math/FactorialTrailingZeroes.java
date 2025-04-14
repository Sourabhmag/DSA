package math;

/**
 * @author smagdum
 * Problem - https://leetcode.com/problems/factorial-trailing-zeroes/
 */
public class FactorialTrailingZeroes {
	public int trailingZeroes(int n) {
		int count = 0;
		for (int i = 5; i <= n; i *= 5) {
			count += n / i;
		}

		return count;
	}
}
