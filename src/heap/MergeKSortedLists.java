package heap;

import java.util.PriorityQueue;

/**
 * @author smagdum
 * Problem - https://www.naukri.com/code360/problems/merge-k-sorted-lists_992772?leftPanelTab=0&utm_source=youtube&utm_medium=affiliate&utm_campaign=Lovebabbar&leftPanelTabValue=PROBLEM
 * Video 76
 */
public class MergeKSortedLists {
	@SuppressWarnings("hiding")
	class LinkedListNode<Integer> {
		int data;
		LinkedListNode<Integer> next;

		public LinkedListNode(int data) {
			this.data = data;
		}
	}

	public static LinkedListNode<Integer> mergeKLists(LinkedListNode<Integer>[] listArray) {
		PriorityQueue<LinkedListNode<Integer>> pq = new PriorityQueue<>(
				(node1, node2) -> Integer.compare(node1.data, node2.data));

		int n = listArray.length;
		for (int i = 0; i < n; i++) {
			pq.offer(listArray[i]);
		}

		LinkedListNode<Integer> res = null;
		LinkedListNode<Integer> temp = res;
		while (!pq.isEmpty()) {
			LinkedListNode<Integer> node = pq.poll();
			LinkedListNode<Integer> temp1 = node.next;
			node.next = null;
			if (temp == null) {
				temp = node;
				res = temp;
			} else {
				temp.next = node;
				temp = temp.next;
			}

			if (temp1 != null) {
				pq.offer(temp1);
			}
		}

		return res;
	}
}
