package bitManipulation;

/**
 * @author smagdum
 *    https://leetcode.com/problems/subtract-the-product-and-sum-of-digits-of-an-integer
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
