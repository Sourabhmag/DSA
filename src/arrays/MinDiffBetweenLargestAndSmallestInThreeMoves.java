package arrays;

import java.util.Arrays;
import java.util.Collections;
import java.util.PriorityQueue;

/**
 * @author smagdum 
 * Problem - https://leetcode.com/problems/minimum-difference-between-largest-and-smallest-value-in-three-moves/
 */
public class MinDiffBetweenLargestAndSmallestInThreeMoves {

	/*
	 * 1st Approach O(nlogn)
	 */
	public int minDifference(int[] arr) {
		int n = arr.length;
		if (n < 5) {
			return 0;
		}

		Arrays.sort(arr);
		int diff = Integer.MAX_VALUE;
		int end = n - 1;
		int moves = 3;
		for (int i = 0; i < 5; i++) {
			int index = end - moves + i;
			if (index < n)
				diff = Math.min(diff, arr[index] - arr[i]);
		}
		return diff;
	}

	/*
	 * 2nd Approach O(n)
	 */
	public int minDifference1(int[] nums) {
		if (nums.length < 5) {
			return 0;
		}
		PriorityQueue<Integer> maxi = new PriorityQueue<>(Collections.reverseOrder());
		PriorityQueue<Integer> mini = new PriorityQueue<>(

		);

		for (int i = 0; i < nums.length; i++) {
			if (maxi.size() < 4) {
				maxi.offer(nums[i]);
			} else if (maxi.peek() > nums[i]) {
				maxi.poll();
				maxi.offer(nums[i]);
			}

			if (mini.size() < 4) {
				mini.offer(nums[i]);
			} else if (mini.peek() < nums[i]) {
				mini.poll();
				mini.offer(nums[i]);
			}
		}

		int minArr[] = new int[4];
		int maxArr[] = new int[4];
		int i = 3;
		while (!maxi.isEmpty()) {
			minArr[i] = maxi.poll();
			i--;
		}

		i = 0;
		while (!mini.isEmpty()) {
			maxArr[i] = mini.poll();
			i++;
		}

		int count = Integer.MAX_VALUE;
		for (i = 0; i < 4; i++) {
			count = Math.min(count, maxArr[i] - minArr[i]);
		}
		return count;
	}
}
