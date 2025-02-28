package tree;

/**
 * @author smagdum
 * Problem - https://www.geeksforgeeks.org/problems/check-for-balanced-tree/1
 * Video 63
 */
public class BalancedTreeCheck {
	boolean flag = true;

	public int height(Node root) {
		if (root == null) {
			return -1;
		}

		int left = height(root.left);
		int right = height(root.right);
		if (Math.abs(left - right) > 1) {
			flag = false;
		}

		return 1 + Math.max(left, right);

	}

	public boolean isBalanced(Node root) {
		height(root);
		return flag;
	}
}
