package sorting;

/**
 * @author smagdum
 * Problem - https://www.naukri.com/code360/problems/sum-of-two-arrays_893186?utm_source=youtube&utm_medium=affiliate&utm_campaign=love_babbar_4
 * Video 21
 */
public class SumOfTwoArrays {
	public static int[] findArraySum(int[] a, int n, int[] b, int m) {
		System.gc();
		int num1 = 0;
		for (int i = 0; i < n; i++) {
			num1 = num1 + a[i] * (int) Math.pow(10, n - i - 1);
		}

		int num2 = 0;
		for (int i = 0; i < m; i++) {
			num2 = num2 + b[i] * (int) Math.pow(10, m - i - 1);
		}

		int num = num1 + num2;

		int size = Integer.toString(num).length();
		int result[] = new int[size];
		while (num > 0) {
			result[size - 1] = num % 10;
			num /= 10;
			size--;
		}
		return result;
	}
}
