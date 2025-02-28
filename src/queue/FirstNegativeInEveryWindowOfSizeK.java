package queue;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

/**
 * @author smagdum
 * Problem - https://www.geeksforgeeks.org/problems/first-negative-integer-in-every-window-of-size-k3345/1
 * Video 61
 */
public class FirstNegativeInEveryWindowOfSizeK {
	static List<Integer> FirstNegativeInteger(int arr[], int k) {
		Queue<Integer> queue = new LinkedList<>();
		List<Integer> ans = new ArrayList<>();

		for (int i = 0; i < k; i++) {
			if (arr[i] < 0) {
				queue.offer(i);
			}
		}

		if (!queue.isEmpty()) {
			ans.add(arr[queue.peek()]);
		} else {
			ans.add(0);
		}

		for (int i = k; i < arr.length; i++) {
			if ((!queue.isEmpty()) && queue.peek() <= i - k) {
				queue.poll();
			}

			if (arr[i] < 0) {
				queue.offer(i);
			}

			if ((!queue.isEmpty()) && queue.peek() > i - k) {
				ans.add(arr[queue.peek()]);
			} else {
				ans.add(0);
			}
		}
		return ans;
	}
}
