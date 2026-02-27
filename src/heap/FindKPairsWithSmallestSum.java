package heap;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.PriorityQueue;

/**
 * @author smagdum
 * Problem - https://leetcode.com/problems/find-k-pairs-with-smallest-sums/
 */
public class FindKPairsWithSmallestSum {
	private class Data {
		int num1;
		int num2;
		int index;
		int sum;

		public Data(int num1, int num2, int index) {
			this.num1 = num1;
			this.num2 = num2;
			this.index = index;
			this.sum = num1 + num2;
		}
	}

	public List<List<Integer>> kSmallestPairs(int[] a1, int[] a2, int k) {

		PriorityQueue<Data> pq = new PriorityQueue<>((a, b) -> Integer.compare(a.sum, b.sum));
		List<List<Integer>> result = new ArrayList<>();
		for (int i = 0; i < a1.length && i < k; i++) {
			pq.offer(new Data(a1[i], a2[0], 0));
		}

		while (k > 0 && !pq.isEmpty()) {
			Data data = pq.poll();
			result.add(Arrays.asList(data.num1, data.num2));
			k--;

			if (data.index + 1 < a2.length) {
				pq.offer(new Data(data.num1, a2[data.index + 1], data.index + 1));
			}
		}
		return result;
	}
}
