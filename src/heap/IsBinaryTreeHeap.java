package heap;

import java.util.LinkedList;
import java.util.Queue;

/**
 * @author smagdum
 * Problem - https://www.geeksforgeeks.org/problems/is-binary-tree-heap/1
 * Video 75
 */
public class IsBinaryTreeHeap {
	class Node {
		int data;
		Node left, right;

		Node(int d) {
			data = d;
			left = right = null;
		}
	}

	boolean isHeap(Node tree) {
		if (tree == null) {
			return true;
		}

		Queue<Node> queue = new LinkedList<>();
		queue.offer(tree);

		boolean incompleteNodeFound = false;

		while (!queue.isEmpty()) {
			Node current = queue.poll();

			if (current.left != null) {
				if (incompleteNodeFound) {
					return false;
				}

				if (current.data < current.left.data) {
					return false;
				}

				queue.offer(current.left);
			} else {
				incompleteNodeFound = true;
			}

			if (current.right != null) {
				if (incompleteNodeFound || current.left == null) {
					return false;
				}

				if (current.data < current.right.data) {
					return false;
				}

				queue.offer(current.right);
			} else {
				incompleteNodeFound = true;
			}
		}

		return true;
	}
}
