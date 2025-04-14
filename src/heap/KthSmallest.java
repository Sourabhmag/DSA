package heap;

import java.util.Collections;
import java.util.PriorityQueue;

/**
 * @author smagdum
 * Problem - https://www.geeksforgeeks.org/problems/kth-smallest-element5635/1
 * Video 75
 */
public class KthSmallest {
	public static int kthSmallest(int[] arr, int k) {
		PriorityQueue<Integer> pq = new PriorityQueue<>(Collections.reverseOrder());
		pq.offer(arr[0]);
		for (int i = 1; i < arr.length; i++) {
			pq.offer(arr[i]);

			while (pq.size() > k) {
				pq.poll();
			}
		}
		return pq.peek();
	}
}
