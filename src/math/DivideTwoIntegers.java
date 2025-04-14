package math;

/**
 * @author smagdum
 * Problem - https://leetcode.com/problems/divide-two-integers/
 */
public class DivideTwoIntegers {
	public int divide(int dividend, int divisor) {
		if (dividend == divisor)
			return 1;
		if (dividend == Integer.MIN_VALUE && divisor == -1) {
			return Integer.MAX_VALUE;
		}
		if (divisor == 1)
			return dividend;
		if (dividend == -1)
			return -dividend;

		int ans = 0;
		int sign = 1;
		if ((dividend > 0 && divisor < 0) || (dividend < 0 && divisor > 0)) {
			sign = -1;
		}
		long num = Math.abs((long) dividend);
		long din = Math.abs((long) divisor);
		while (num >= din) {
			int p = 0;
			while (num >= din << p)
				p++;

			p--;
			num -= din << p;
			ans += 1 << p;
		}

		if (ans >= Math.pow(2, 31) && sign == 1)
			return Integer.MAX_VALUE;
		if (ans >= Math.pow(2, 31) && sign == -1)
			return Integer.MIN_VALUE;

		return sign * ans;
	}
}
