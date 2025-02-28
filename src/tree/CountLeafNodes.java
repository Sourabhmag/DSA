package tree;


/**
 * @author smagdum
 * Problem - https://www.naukri.com/code360/problems/count-leaf-nodes_893055?source=youtube&campaign=LoveBabbar_Codestudio&utm_source=youtube&utm_medium=affiliate&utm_campaign=LoveBabbar_Codestudio&leftPanelTabValue=PROBLEM
 * Video 62
 */
public class CountLeafNodes {
	class BinaryTreeNode<T> {
		T data;
		BinaryTreeNode<T> left;
		BinaryTreeNode<T> right;

		public BinaryTreeNode(T data) {
			this.data = data;
		}
	}

	static int getLeafNodes(BinaryTreeNode<Integer> root, int count) {
		if (root.left == null && root.right == null) {
			count++;
			return count;
		}

		if (root.left != null) {
			count = getLeafNodes(root.left, count);
		}

		if (root.right != null) {
			count = getLeafNodes(root.right, count);
		}

		return count;
	}

	public static int noOfLeafNodes(BinaryTreeNode<Integer> root) {
		return getLeafNodes(root, 0);
	}
}
