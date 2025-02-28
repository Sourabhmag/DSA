package tree;

/**
 * @author smagdum
 * Problem - https://www.geeksforgeeks.org/problems/lowest-common-ancestor-in-a-binary-tree/1
 * Video 65
 */
public class LCAInBinaryTree {
	Node lca(Node root, int n1, int n2) {
		if (root == null) {
			return null;
		}

		Node lca1 = lca(root.left, n1, n2);
		Node lca2 = lca(root.right, n1, n2);

		if (root.data == n1) {
			lca1 = root;
		}

		if (root.data == n2) {
			lca2 = root;
		}

		if (lca1 != null && lca2 != null) {
			return root;
		}

		if (lca1 != null) {
			return lca1;
		}

		return lca2;
	}
}
