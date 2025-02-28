package tree;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Queue;
import java.util.TreeMap;


/**
 * @author smagdum
 * Problem - https://www.geeksforgeeks.org/problems/left-view-of-binary-tree/1
 * Video 64
 */
public class LeftViewOfBinaryTree {
	class Pair {
		int level;
		Node node;

		Pair(int level, Node node) {
			this.level = level;
			this.node = node;
		}
	}

	// Function to return list containing elements of left view of binary tree.
	ArrayList<Integer> leftView(Node root) {
		ArrayList<Integer> ans = new ArrayList<>();
		if (root == null) {
			return ans;
		}

		TreeMap<Integer, Integer> nodes = new TreeMap<>();
		Queue<Pair> queue = new LinkedList<>();
		queue.offer(new Pair(0, root));

		while (!queue.isEmpty()) {
			Pair temp = queue.poll();
			Node frontNode = temp.node;
			int level = temp.level;

			if (!nodes.containsKey(level)) {
				nodes.put(level, frontNode.data);
			}

			if (frontNode.left != null) {
				queue.offer(new Pair(level + 1, frontNode.left));
			}

			if (frontNode.right != null) {
				queue.offer(new Pair(level + 1, frontNode.right));
			}
		}

		for (Integer data : nodes.values()) {
			ans.add(data);
		}
		return ans;
	}
}
