package hashing;

import java.util.Arrays;
import java.util.HashMap;

/**
 * @author smagdum
 * Problem - https://leetcode.com/problems/finding-pairs-with-a-certain-sum/
 */
public class FindPairsWithCertainSum {
	int[] nums1;
	int[] nums2;

	HashMap<Integer, Integer> freq2;

	public FindPairsWithCertainSum(int[] nums1, int[] nums2) {
		this.nums1 = nums1;
		Arrays.sort(nums1);
		this.nums2 = nums2;
		freq2 = new HashMap<>();
		for (int num : nums2) {
			freq2.put(num, freq2.getOrDefault(num, 0) + 1);
		}
	}

	public void add(int index, int val) {
		freq2.put(nums2[index], freq2.get(nums2[index]) - 1);
		nums2[index] += val;
		freq2.put(nums2[index], freq2.getOrDefault(nums2[index], 0) + 1);
	}

	public int count(int tot) {
		int count = 0;
		for (int num : nums1) {
			count += freq2.getOrDefault(tot - num, 0);
		}
		return count;
	}
}

/**
 * Your FindSumPairs object will be instantiated and called as such:
 * FindSumPairs obj = new FindSumPairs(nums1, nums2); obj.add(index,val); int
 * param_2 = obj.count(tot);
 */