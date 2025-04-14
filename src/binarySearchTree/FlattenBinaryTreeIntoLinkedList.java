package binarySearchTree;

import java.util.ArrayList;

/**
 * @author smagdum
 * Problem - https://leetcode.com/problems/flatten-binary-tree-to-linked-list/
 * Video 71
 */
public class FlattenBinaryTreeIntoLinkedList {
	public void inOrder(TreeNode root, ArrayList<TreeNode> list) {
		if (root == null) {
			return;
		}
		list.add(root);
		inOrder(root.left, list);
		inOrder(root.right, list);
	}

	public void flatten(TreeNode root) {
		if (root == null) {
			return;
		}
		ArrayList<TreeNode> list = new ArrayList<>();
		inOrder(root, list);
		int n = list.size();
		for (int i = 0; i < n - 1; i++) {
			list.get(i).right = list.get(i + 1);
			list.get(i).left = null;
		}

		list.get(n - 1).right = null;
		list.get(n - 1).left = null;
	}
}
