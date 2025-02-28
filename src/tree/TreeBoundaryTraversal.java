package tree;

import java.util.ArrayList;

/**
 * @author smagdum
 * Problem - https://www.geeksforgeeks.org/problems/boundary-traversal-of-binary-tree/1
 * Video 64
 */
public class TreeBoundaryTraversal {
	void addLeftNodes(Node node, ArrayList<Integer> res) {
		if (node.left == null && node.right == null) {
			return;
		}

		res.add(node.data);
		if (node.left != null) {
			addLeftNodes(node.left, res);
		} else {
			addLeftNodes(node.right, res);
		}
	}

	void addLeafNodes(Node node, ArrayList<Integer> res) {
		if (node.left == null && node.right == null) {
			res.add(node.data);
			return;
		}
		if (node.left != null) {
			addLeafNodes(node.left, res);
		}
		if (node.right != null) {
			addLeafNodes(node.right, res);
		}
	}

	void addRightNodes(Node node, ArrayList<Integer> res) {
		if (node.left == null && node.right == null) {
			return;
		}

		if (node.right != null) {
			addRightNodes(node.right, res);
		} else {
			addRightNodes(node.left, res);
		}

		res.add(node.data);
	}

	ArrayList<Integer> boundaryTraversal(Node node) {
		ArrayList<Integer> res = new ArrayList<>();
		if (node == null) {
			return res;
		}
		res.add(node.data);

		if (node.left == null && node.right == null) {
			return res;
		}

		if (node.left != null) {
			addLeftNodes(node.left, res);
		}

		addLeafNodes(node, res);
		if (node.right != null)
			addRightNodes(node.right, res);
		return res;
	}
}
