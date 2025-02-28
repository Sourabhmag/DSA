package queue;

import java.util.ArrayList;
import java.util.Deque;
import java.util.LinkedList;

/**
 * @author smagdum
 * Problem - https://www.naukri.com/code360/problems/sum-of-minimum-and-maximum-elements-of-all-subarrays-of-size-k_1171047?leftPanelTabValue=PROBLEM
 * Video 61
 */
public class SumOfMinimumAndMaximumElementsOfAllSubarraysOfSizeK {
	public static long sumOfMaxAndMin(ArrayList<Integer> nums, int n, int k) {
		Deque<Integer> mini = new LinkedList<>();
		Deque<Integer> maxi = new LinkedList<>();

		for (int i = 0; i < k; i++) {

			while (!mini.isEmpty() && nums.get(mini.getLast()) >= nums.get(i)) {
				mini.pollLast();
			}

			while (!maxi.isEmpty() && nums.get(maxi.getLast()) <= nums.get(i)) {
				maxi.pollLast();
			}

			mini.addLast(i);
			maxi.addLast(i);
		}

		long sum = 0;
		sum += nums.get(mini.peek()) + nums.get(maxi.peek());
		for (int i = k; i < n; i++) {

			while (!mini.isEmpty() && i - mini.peek() >= k) {
				mini.poll();
			}

			while (!maxi.isEmpty() && i - maxi.peek() >= k) {
				maxi.poll();
			}

			while (!mini.isEmpty() && nums.get(mini.getLast()) >= nums.get(i)) {
				mini.pollLast();
			}

			while (!maxi.isEmpty() && nums.get(maxi.getLast()) <= nums.get(i)) {
				maxi.pollLast();
			}

			mini.addLast(i);
			maxi.addLast(i);
			sum += nums.get(mini.peek()) + nums.get(maxi.peek());
		}

		return sum;
	}
}
