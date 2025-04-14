package binarySearchTree;

import java.util.ArrayList;

/**
 * @author smagdum
 * Problem - https://leetcode.com/problems/two-sum-iv-input-is-a-bst/
 * Video 71
 */
public class TwoSum4InputIsBST {
	public void inOrder(TreeNode root, ArrayList<Integer> nums) {
		if (root == null) {
			return;
		}

		inOrder(root.left, nums);
		nums.add(root.val);
		inOrder(root.right, nums);
	}

	public boolean findTarget(TreeNode root, int k) {
		ArrayList<Integer> nums = new ArrayList<>();
		inOrder(root, nums);

		int i = 0;
		int j = nums.size() - 1;

		while (i < j) {
			if (nums.get(i) + nums.get(j) == k) {
				return true;
			} else if (nums.get(i) + nums.get(j) < k) {
				i++;
			} else {
				j--;
			}
		}
		return false;
	}
}
