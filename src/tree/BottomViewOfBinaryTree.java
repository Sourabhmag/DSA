package tree;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Queue;
import java.util.TreeMap;


/**
 * @author smagdum
 * Problem - https://www.geeksforgeeks.org/problems/bottom-view-of-binary-tree/1
 * Video 64
 */
public class BottomViewOfBinaryTree {
	class Pair {
		int hd;
		Node node;

		Pair(int hd, Node node) {
			this.hd = hd;
			this.node = node;
		}
	}

	public ArrayList<Integer> bottomView(Node root) {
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
			int hd = temp.hd;

			if (!nodes.containsKey(hd)) {
				nodes.put(hd, frontNode.data);
			}
			nodes.put(hd, frontNode.data);
			if (frontNode.left != null) {
				queue.offer(new Pair(hd - 1, frontNode.left));
			}

			if (frontNode.right != null) {
				queue.offer(new Pair(hd + 1, frontNode.right));
			}
		}

		for (Integer data : nodes.values()) {
			ans.add(data);
		}
		return ans;
	}
}
