package bitManipulation;

/**
 * @author smagdum
 *         https://leetcode.com/problems/subtract-the-product-and-sum-of-digits-of-an-integer
 * 
 *         Input: n = 234 
 *         Output: 15 
 *         Explanation: 
 *         		Product of digits = 2 * 3 * 4 = 24 
 *         		Sum of digits = 2 + 3 + 4 = 9 
 *         		Result = 24 - 9 = 15
 */
public class SubtractProductAndSum {

	public static void main(String[] args) {
		System.out.println(subtractProductAndSum(1234));
	}

	public static int subtractProductAndSum(int n) {
		int sum = 0;
		int product = 1;

		while (n != 0) {
			int num = n % 10;
			n /= 10;
			sum += num;
			product *= num;
		}
		return product - sum;
	}
}
