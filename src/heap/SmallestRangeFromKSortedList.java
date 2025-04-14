package heap;

import java.util.PriorityQueue;

/**
 * @author smagdum
 * Problem - https://www.naukri.com/code360/problems/smallest-range-from-k-sorted-list_1069356?leftPanelTab=0&utm_source=youtube&utm_medium=affiliate&utm_campaign=Lovebabbar&leftPanelTabValue=PROBLEM
 * Video 77
 */
public class SmallestRangeFromKSortedList {
	static class Node {
		int data;
		int row;
		int col;

		public Node(int data, int row, int col) {
			this.data = data;
			this.row = row;
			this.col = col;
		}
	}

	public static int kSorted(int[][] a, int k, int n) {
		PriorityQueue<Node> minHeap = new PriorityQueue<>((n1, n2) -> Integer.compare(n1.data, n2.data));

		PriorityQueue<Node> maxHeap = new PriorityQueue<>((n1, n2) -> Integer.compare(n2.data, n1.data));

		for (int i = 0; i < k; i++) {
			minHeap.offer(new Node(a[i][0], i, 0));
			maxHeap.offer(new Node(a[i][0], i, 0));
		}

		int range = Integer.MAX_VALUE;
		while (!minHeap.isEmpty() && !maxHeap.isEmpty()) {
			Node minNode = minHeap.poll();
			Node maxNode = maxHeap.peek();

			range = Math.min(range, maxNode.data - minNode.data + 1);
			if (minNode.col + 1 < n) {
				int row = minNode.row;
				int col = minNode.col;
				minHeap.offer(new Node(a[row][col + 1], row, col + 1));
				maxHeap.offer(new Node(a[row][col + 1], row, col + 1));
			} else {
				break;
			}
		}
		return range;
	}
}