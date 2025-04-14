package binarySearchTree;

/**
 * @author smagdum
 * Problem - https://www.naukri.com/code360/problems/largest-bst-subtree_893103?leftPanelTab=0&utm_source=youtube&utm_medium=affiliate&utm_campaign=Lovebabbar&leftPanelTabValue=PROBLEM
 * Video 73
 */
public class SizeOfLargestBSTInBinaryTree {
	static class Info {
		int max;
		int min;
		boolean isBST;
		int size;

		public Info(int max, int min, boolean isBST, int size) {
			this.max = max;
			this.min = min;
			this.isBST = isBST;
			this.size = size;
		}
	}

	static int ans;

	public static Info getLargestBST(TreeNode root) {
		if (root == null) {
			return new Info(Integer.MIN_VALUE, Integer.MAX_VALUE, true, 0);
		}

		Info leftData = getLargestBST(root.left);
		Info rightData = getLargestBST(root.right);

		Info currData = new Info(0, 0, false, 0);
		currData.min = Math.min(root.data, leftData.min);
		currData.max = Math.max(root.data, rightData.max);
		currData.size = leftData.size + rightData.size + 1;

		if (leftData.isBST && rightData.isBST && root.data > leftData.max && root.data < rightData.min) {
			currData.isBST = true;
			ans = Math.max(ans, currData.size);
		} else {
			currData.isBST = false;
		}

		return currData;
	}

	public static int largestBST(TreeNode root) {
		ans = 0;
		getLargestBST(root);
		return ans;
	}
}
