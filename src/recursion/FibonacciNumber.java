package recursion;

/**
 * @author smagdum
 * Problem - https://leetcode.com/problems/fibonacci-number/
 * Video - 32
 */
public class FibonacciNumber {
	public int fib(int n) {
		int n0 = 0;
		int n1 = 1;
		if (n <= 0) {
			return n0;
		}

		if (n == 1 || n == 2) {
			return n1;
		}

		int res = 1;
		int temp = 0;
		for (int i = 3; i <= n; i++) {
			temp = res;
			res = n1 + res;
			n1 = temp;
		}
		return res;
	}
}
