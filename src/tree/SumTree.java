package tree;

/**
 * @author smagdum
 * Problem - https://www.geeksforgeeks.org/problems/sum-tree/1
 * Video 63
 */
public class SumTree {
	boolean flag = true;

	int sumTree(Node root) {
		if (root.left == null && root.right == null) {
			return root.data;
		}

		int left = 0;
		if (root.left != null)
			left = sumTree(root.left);

		int right = 0;
		if (root.right != null)
			right = sumTree(root.right);

		if (root.data != left + right) {
			flag = false;
		}

		return left + right + root.data;
	}

	boolean isSumTree(Node root) {

		sumTree(root);
		return flag;

	}
}
