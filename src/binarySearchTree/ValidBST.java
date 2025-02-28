package binarySearchTree;

/**
 * @author smagdum
 * Problem - https://www.naukri.com/code360/problems/validate-bst_799483?leftPanelTab=0&leftPanelTabValue=PROBLEM
 * Video 70
 */
public class ValidBST {
	static int val = Integer.MIN_VALUE;
	static boolean bst = true;

	public static void isBST(BinaryTreeNode<Integer> root) {
		if (root == null) {
			return;
		}

		isBST(root.left);
		if (root.data < val) {
			bst = false;

		} else {
			val = root.data;
		}
		isBST(root.right);
	}

	public static boolean validateBST(BinaryTreeNode<Integer> root) {
		val = Integer.MIN_VALUE;
		bst = true;
		isBST(root);
		return bst;
	}

	@SuppressWarnings("hiding")
	public class BinaryTreeNode<Integer> {
		int data;
		BinaryTreeNode<Integer> left;
		BinaryTreeNode<Integer> right;

		public BinaryTreeNode(int data) {
			this.data = data;
		}
	}
}
