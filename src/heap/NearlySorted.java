package heap;

import java.util.PriorityQueue;

/**
 * @author smagdum
 * Problem - https://www.geeksforgeeks.org/problems/nearly-sorted-1587115620/1?utm_source=geeksforgeeks&utm_medium=article_practice_tab&utm_campaign=article_practice_tab
 */
public class NearlySorted {
	public void nearlySorted(int[] arr, int k) {
		// code here
		int n = arr.length;
		PriorityQueue<Integer> pq = new PriorityQueue<>();
		int i;

		for (i = 0; i <= k && i < n; i++) {
			pq.offer(arr[i]);
		}

		int index = 0;
		while (i < n) {
			arr[index++] = pq.poll();
			pq.offer(arr[i++]);
		}

		while (!pq.isEmpty()) {
			arr[index++] = pq.poll();
		}
	}
}
