package tree;

/**
 * @author smagdum
 * Problem - https://www.geeksforgeeks.org/problems/height-of-binary-tree/1
 * Video 63
 */
public class HeightOfBinaryTree {
	int height(Node node) {
		if (node == null) {
			return -1;
		}

		int left = height(node.left);
		int right = height(node.right);

		int ans = Math.max(left, right) + 1;
		return ans;
	}
}

class Node {
	int data;
	Node left, right;

	Node(int item) {
		data = item;
		left = right = null;
	}
}
