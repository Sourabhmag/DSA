package binarySearchTree;

/**
 * @author smagdum
 * Problem - https://leetcode.com/problems/construct-binary-search-tree-from-preorder-traversal/
 * video - 71
 */
public class ConstructBinarySearchTreeFromPreOrder {
	int i = 0;

	public TreeNode constructBST(int pre[], int min, int max) {
		if (i >= pre.length || pre[i] < min || pre[i] > max) {
			return null;
		}

		TreeNode root = new TreeNode(pre[i++]);
		root.left = constructBST(pre, min, root.val);
		root.right = constructBST(pre, root.val, max);
		return root;
	}

	public TreeNode bstFromPreorder(int[] preorder) {
		int min = Integer.MIN_VALUE;
		int max = Integer.MAX_VALUE;

		return constructBST(preorder, min, max);
	}
}
