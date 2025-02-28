package tree;

import java.util.ArrayList;

/**
 * @author smagdum
 * Problem - https://www.geeksforgeeks.org/problems/kth-ancestor-in-a-tree/1
 * Video 65
 */
public class KthAncestorInTheTree {
	int kAncestor = -1;

	public void getAncestor(Node node, int k, int n, ArrayList<Integer> list) {
		if (node == null) {
			return;
		}

		int index = list.size() - k;

		if (node.data == n && index >= 0) {
			kAncestor = list.get(index);
			return;
		}
		list.add(node.data);
		getAncestor(node.left, k, n, list);
		getAncestor(node.right, k, n, list);
		list.remove(list.size() - 1);
	}

	public int kthAncestor(Node root, int k, int node) {
		getAncestor(root, k, node, new ArrayList<>());
		return kAncestor;
	}
}
