package tree;

import java.util.ArrayList;
import java.util.List;

/**
 * @author smagdum
 * Problem - https://leetcode.com/problems/path-sum-iii/
 * Note - More optimized way is available, explore and solve
 */
public class PathSumIII {
	int count;

	public void check(List<Integer> path, int target) {
		long sum = 0;
		for (int i = path.size() - 1; i >= 0; i--) {
			sum += path.get(i);
			if (sum == target) {
				count++;
			}
		}
	}

	public void getCount(TreeNode node, int target, List<Integer> path) {
		if (node == null) {
			return;
		}

		path.add(node.val);
		check(path, target);

		getCount(node.left, target, path);
		getCount(node.right, target, path);

		path.remove(path.size() - 1);
	}

	public int pathSum(TreeNode root, int targetSum) {
		count = 0;
		if (root == null) {
			return 0;
		}
		getCount(root, targetSum, new ArrayList<>());
		return count;
	}

	public class TreeNode {
		int val;
		TreeNode left;
		TreeNode right;

		TreeNode() {
		}

		TreeNode(int val) {
			this.val = val;
		}

		TreeNode(int val, TreeNode left, TreeNode right) {
			this.val = val;
			this.left = left;
			this.right = right;
		}
	}
}
