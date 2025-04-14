package math;

/**
 * @author smagdum
 * Problem - https://leetcode.com/problems/power-of-three/
 */
public class PowerOfThree {
	public boolean isPowerOfThree(int n) {
		if (n == 0)
			return false;

		if (n == 1)
			return true;

		if (n > 1)
			return n % 3 == 0 && isPowerOfThree(n / 3);
		else
			return false;
	}
}
