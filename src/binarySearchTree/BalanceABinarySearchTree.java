package binarySearchTree;

import java.util.ArrayList;

/**
 * @author smagdum
 * Problem - https://leetcode.com/problems/balance-a-binary-search-tree/
 * Video - 71
 */
public class BalanceABinarySearchTree {

	private void inOrder(TreeNode root, ArrayList<TreeNode> list) {
		if (root == null) {
			return;
		}

		inOrder(root.left, list);
		list.add(root);
		inOrder(root.right, list);
	}

	private TreeNode buildBBT(ArrayList<TreeNode> list, int start, int end) {
		if (start <= end) {
			int mid = start + (end - start) / 2;
			TreeNode root = list.get(mid);
			root.left = buildBBT(list, start, mid - 1);
			root.right = buildBBT(list, mid + 1, end);
			return root;
		}
		return null;
	}

	public TreeNode balanceBST(TreeNode root) {
		ArrayList<TreeNode> list = new ArrayList<>();
		inOrder(root, list);
		int n = list.size();
		return buildBBT(list, 0, n - 1);
	}
}

class TreeNode {
	int val;
	int data;
	TreeNode left;
	TreeNode right;

	TreeNode() {
	}

	TreeNode(int val) {
		this.val = val;
		this.data = val;
	}

	TreeNode(int val, TreeNode left, TreeNode right) {
		this.val = val;
		this.left = left;
		this.right = right;
	}
}
