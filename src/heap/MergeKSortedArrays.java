package heap;

import java.util.ArrayList;
import java.util.PriorityQueue;

/**
 * @author smagdum
 * Problem - https://www.naukri.com/code360/problems/merge-k-sorted-arrays_975379?leftPanelTab=0&utm_source=youtube&utm_medium=affiliate&utm_campaign=Lovebabbar&leftPanelTabValue=PROBLEM
 * Video 76
 */
public class MergeKSortedArrays {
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

	public static ArrayList<Integer> mergeKSortedArrays(ArrayList<ArrayList<Integer>> kArrays, int k) {
		PriorityQueue<Node> pq = new PriorityQueue<>((a, b) -> Integer.compare(a.data, b.data));

		for (int i = 0; i < kArrays.size(); i++) {
			pq.offer(new Node(kArrays.get(i).get(0), i, 0));
		}

		ArrayList<Integer> res = new ArrayList<>();
		while (!pq.isEmpty()) {
			Node node = pq.poll();
			res.add(node.data);
			if (node.col + 1 < kArrays.get(node.row).size()) {
				pq.offer(new Node(kArrays.get(node.row).get(node.col + 1), node.row, node.col + 1));
			}
		}
		return res;
	}
}
