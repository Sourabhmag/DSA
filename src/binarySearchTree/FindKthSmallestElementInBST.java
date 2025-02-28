package binarySearchTree;

import binarySearchTree.ValidBST.BinaryTreeNode;

/**
 * @author smagdum
 * Problem - https://www.naukri.com/code360/problems/find-k-th-smallest-element-in-bst_1069333?leftPanelTab=0
 * Video 70
 */
public class FindKthSmallestElementInBST {
	static int ans = -1;
	static int count = 0;

	public static void getKthSmallestElement(BinaryTreeNode<Integer> root, int k) {
		if (root == null) {
			return;
		}

		if (count < k) {
			getKthSmallestElement(root.left, k);
			count++;
			if (count == k) {
				ans = root.data;
				return;
			}
			getKthSmallestElement(root.right, k);
		}

	}

	public static int kthSmallest(BinaryTreeNode<Integer> root, int k) {

		count = 0;
		ans = -1;
		BinaryTreeNode<Integer> curr = root;
		getKthSmallestElement(curr, k);
		return ans;

	}
}
