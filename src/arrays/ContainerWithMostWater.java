package arrays;

/**
 * @author smagdum
 * Problem - https://leetcode.com/problems/container-with-most-water/
 */
public class ContainerWithMostWater {
	public int maxArea(int[] arr) {
		int n = arr.length;
		int i = 0;
		int j = n - 1;
		int max = Integer.MIN_VALUE;
		int ans = 0;
		while (i < j) {
			if (arr[i] <= arr[j]) {
				ans = (j-i)*arr[i];
				i++;
			} else {
				ans = (j-i)*arr[i];
				j--;
			}
			if(ans > max) max = ans;
		}
		return max;
	}
}
