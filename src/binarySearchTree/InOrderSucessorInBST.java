package binarySearchTree;

import binarySearchTree.ValidBST.BinaryTreeNode;

/**
 * @author smagdum
 * Problem - https://www.naukri.com/code360/problems/inorder-sucessor_799913?leftPanelTabValue=PROBLEM
 */
public class InOrderSucessorInBST {
	static int flag;
	static BinaryTreeNode<Integer> ans;

	public static void inOrder(BinaryTreeNode<Integer> root, BinaryTreeNode<Integer> node) {
		if (root == null || flag == 0) {
			return;
		}

		inOrder(root.left, node);
		if (flag == 1) {
			ans = root;
			flag--;
			return;
		}
		if (root.data == node.data) {
			flag--;
		}
		inOrder(root.right, node);

	}

	public static BinaryTreeNode<Integer> inorderSuccesor(BinaryTreeNode<Integer> root, BinaryTreeNode<Integer> node) {
		flag = 2;
		ans = null;
		inOrder(root, node);
		return ans;
	}
}
