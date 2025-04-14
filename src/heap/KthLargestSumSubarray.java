package heap;

import java.util.ArrayList;
import java.util.PriorityQueue;

/**
 * @author smagdum
 * Problem - https://www.naukri.com/code360/problems/k-th-largest-sum-contiguous-subarray_920398?leftPanelTab=0&utm_source=youtube&utm_medium=affiliate&utm_campaign=Lovebabbar&leftPanelTabValue=PROBLEM
 * Video 76
 */
public class KthLargestSumSubarray {
	public static int getKthLargest(ArrayList<Integer> arr, int k) {

		PriorityQueue<Integer> pq = new PriorityQueue<>();

		int n = arr.size();
		for (int i = 0; i < n; i++) {
			int sum = 0;
			for (int j = i; j < n; j++) {
				sum += arr.get(j);

				if (pq.size() < k) {
					pq.offer(sum);
				} else {
					if (pq.peek() < sum) {
						pq.poll();
						pq.offer(sum);
					}
				}
			}
		}
		return pq.peek();
	}
}
