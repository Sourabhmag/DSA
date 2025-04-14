package arrays;

/**
 * @author smagdum
 * Problem - https://leetcode.com/problems/rotate-array/?envType=study-plan-v2&envId=top-interview-150
 */
public class RotateArray {
	public void rotate(int[] nums, int k) {
		int n = nums.length;
		k = k % n;
		reverse(nums, 0, n - 1);
		System.gc();
		reverse(nums, 0, k - 1);
		System.gc();
		reverse(nums, k, n - 1);
		System.gc();
	}

	public void reverse(int nums[], int start, int end) {
		while (start <= end) {
			int temp = nums[start];
			nums[start++] = nums[end];
			nums[end--] = temp;
		}
	}
}
