package binarySearchTree;

import java.util.ArrayList;
import java.util.List;
import java.util.Stack;

/**
 * @author smagdum
 * Problem - https://www.naukri.com/code360/problems/h_920474?leftPanelTab=0&utm_source=youtube&utm_medium=affiliate&utm_campaign=Lovebabbar&leftPanelTabValue=PROBLEM
 * video 72
 */
public class MergeTwoBSTs {
	public static List<Integer> inOrder(TreeNode root) {
		List<Integer> result = new ArrayList<>();
		Stack<TreeNode> stack = new Stack<>();
		TreeNode curr = root;

		while (curr != null || !stack.isEmpty()) {
			while (curr != null) {
				stack.push(curr);
				curr = curr.left;
			}
			curr = stack.pop();
			result.add(curr.data);
			curr = curr.right;
		}
		return result;
	}

	// Merges two sorted lists into one
	public static List<Integer> mergeSortedArray(List<Integer> arr1, List<Integer> arr2) {
		List<Integer> res = new ArrayList<>();
		int i = 0, j = 0, n1 = arr1.size(), n2 = arr2.size();

		while (i < n1 && j < n2) {
			if (arr1.get(i) <= arr2.get(j)) {
				res.add(arr1.get(i++));
			} else {
				res.add(arr2.get(j++));
			}
		}
		while (i < n1)
			res.add(arr1.get(i++));
		while (j < n2)
			res.add(arr2.get(j++));

		return res;
	}

	public static List<Integer> mergeBST(TreeNode root1, TreeNode root2) {
		List<Integer> inOrder1 = inOrder(root1); // Iterative inorder traversal
		List<Integer> inOrder2 = inOrder(root2);
		return mergeSortedArray(inOrder1, inOrder2);
	}
}
