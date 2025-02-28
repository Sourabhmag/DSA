package binarySearchTree;

/**
 * @author smagdum
 * Problem - https://www.naukri.com/code360/problems/search-in-bst_1402878
 * Video - 69
 */
public class SearchInBST {
	public static boolean searchInBST(BinaryTreeNode root, int x) {
		BinaryTreeNode curr = root;
		while (curr != null) {
			if (curr.data == x) {
				return true;
			} else if (curr.data > x) {
				curr = curr.left;
			} else {
				curr = curr.right;
			}
		}
		return false;
	}

	public class BinaryTreeNode {
		int data;
		BinaryTreeNode left;
		BinaryTreeNode right;

		BinaryTreeNode() {
			this.data = 0;
			this.left = null;
			this.right = null;
		}

		BinaryTreeNode(int data) {
			this.data = data;
			this.left = null;
			this.right = null;
		}

		BinaryTreeNode(int data, BinaryTreeNode left, BinaryTreeNode right) {
			this.data = data;
			this.left = left;
			this.right = right;
		}
	}
}
