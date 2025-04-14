package binarySearchTree;

/**
 * @author smagdum
 * Problem - https://leetcode.com/problems/binary-search-tree-iterator/
 */
public class BinarySearchTreeIterator {
	int list[];
	int size;
	int ptr;

	public BinarySearchTreeIterator(TreeNode root) {
		list = new int[100001];
		ptr = 0;
		size = 0;
		inOrder(root);
	}

	public int next() {
		if (ptr >= 0 && ptr < size) {
			return list[ptr++];
		}
		return -1;
	}

	public boolean hasNext() {
		return ptr < size ? true : false;
	}

	public void inOrder(TreeNode root) {
		if (root == null) {
			return;
		}

		inOrder(root.left);
		list[size++] = root.val;
		inOrder(root.right);
	}
}
