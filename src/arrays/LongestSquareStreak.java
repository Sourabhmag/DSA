package arrays;

/**
 * @author smagdum
 * Problem - https://leetcode.com/problems/longest-square-streak-in-an-array/description/
 */
public class LongestSquareStreak {
	public int longestSquareStreak(int[] nums) {
		boolean arr[] = new boolean[1000001];
		for (int val : nums) {
			arr[val] = true;
		}
		int cnt = -1;
		for (int i = 2; i * i < arr.length; i++) {
			int count = 0;
			int val = i;

			while (val < arr.length && val >= 2 && arr[val]) {
				count++;
				val *= val;
			}
			if (count > 1) {
				cnt = Math.max(cnt, count);
			}
		}
		return cnt;
	}
}
