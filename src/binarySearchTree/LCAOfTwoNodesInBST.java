package binarySearchTree;

import binarySearchTree.ValidBST.BinaryTreeNode;

/**
 * @author smagdum
 * Problem - https://www.naukri.com/code360/problems/lca-in-a-bst_981280?leftPanelTab=0&leftPanelTabValue=PROBLEM
 * Video 70
 */
public class LCAOfTwoNodesInBST {
	public static BinaryTreeNode<Integer> LCAinaBST(BinaryTreeNode<Integer> root, BinaryTreeNode<Integer> p,
			BinaryTreeNode<Integer> q) {
		if (root == null) {
			return null;
		}

		if (root.data < p.data && root.data < q.data) {
			return LCAinaBST(root.right, p, q);
		} else if (root.data > p.data && root.data > q.data) {
			return LCAinaBST(root.left, p, q);
		}
		return root;
	}
}
