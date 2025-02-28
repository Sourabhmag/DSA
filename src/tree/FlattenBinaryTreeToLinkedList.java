package tree;

/**
 * @author smagdum
 * Problem - https://www.geeksforgeeks.org/problems/flatten-binary-tree-to-linked-list/1
 * Video - 68
 */
public class FlattenBinaryTreeToLinkedList {
	public static void flatten(Node root) {
		Node curr = root;
		while (curr != null) {
			if (curr.left == null) {
				curr = curr.right;
			} else {
				Node prev = curr.left;
				while (prev.right != null && prev.right != curr) {
					prev = prev.right;
				}

				if (prev.right == null) {
					prev.right = curr.right;
					curr.right = curr.left;
					curr.left = null;
					curr = curr.right;

				}
			}
		}
	}
}
