package binarySearchTree;

import java.util.ArrayList;
import java.util.List;

import binarySearchTree.ValidBST.BinaryTreeNode;

/**
 * @author smagdum
 * Problem - https://www.naukri.com/code360/problems/_893049?topList=love-babbar-dsa-sheet-problems&leftPanelTab=0&leftPanelTabValue=PROBLEM
 * Video 70
 */
public class PredecessorAndSuccessorInBST {
	public static List<Integer> predecessorSuccessor(BinaryTreeNode<Integer> root, int key) {
		ArrayList<Integer> ans = new ArrayList<>();
		int succ = -1;
		BinaryTreeNode<Integer> curr1 = root;
		while (curr1 != null) {
			if (curr1.data <= key) {
				curr1 = curr1.right;
			} else {
				succ = curr1.data;
				curr1 = curr1.left;

			}
		}
		int pred = -1;
		while (root != null) {
			if (root.data >= key) {
				root = root.left;
			} else {
				pred = root.data;
				root = root.right;
			}
		}
		ans.add(pred);
		ans.add(succ);
		return ans;
	}
}
