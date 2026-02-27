package queue;

import java.util.Deque;
import java.util.LinkedList;

/**
 * @author smagdum
 * Problem - https://leetcode.com/problems/sliding-window-maximum/description/
 */
public class SlidingWindowMaximum {
	public int[] maxSlidingWindow(int[] arr, int k) {
		int n = arr.length;
		Deque<Integer> dq = new LinkedList<>();
		int result[] = new int[n - k + 1];
		dq.offer(0);
		for (int i = 1; i < k; i++) {
			while (!dq.isEmpty() && arr[dq.getLast()] < arr[i]) {
				dq.removeLast();
			}
			dq.addLast(i);
		}
		result[0] = arr[dq.getFirst()];

		for (int left = 1, right = k; right < n; left++, right++) {
			if (dq.getFirst() < left) {
				dq.removeFirst();
			}

			while (!dq.isEmpty() && arr[dq.getLast()] < arr[right]) {
				dq.removeLast();
			}
			dq.addLast(right);
			result[left] = arr[dq.getFirst()];
		}
		return result;
	}
}
