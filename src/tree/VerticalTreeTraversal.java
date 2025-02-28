package tree;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Queue;
import java.util.TreeMap;

/**
 * @author smagdum
 * Problem - https://www.geeksforgeeks.org/problems/print-a-binary-tree-in-vertical-order/1
 * Video 64
 */
public class VerticalTreeTraversal {
	static class Triplet {
		Node node;
		int hd;
		int level;

		Triplet(Node node, int hd, int level) {
			this.node = node;
			this.hd = hd;
			this.level = level;
		}

	}

	public ArrayList<ArrayList<Integer>> verticalOrder(Node root) {
		TreeMap<Integer, TreeMap<Integer, ArrayList<Integer>>> nodes = new TreeMap<>();
		Queue<Triplet> q = new LinkedList<>();
		ArrayList<ArrayList<Integer>> ans = new ArrayList<>();

		if (root == null) {
			return ans;
		}

		q.offer(new Triplet(root, 0, 0));

		while (!q.isEmpty()) {
			Triplet temp = q.poll();
			Node frontNode = temp.node;
			int hd = temp.hd;
			int level = temp.level;

			if (!nodes.containsKey(hd)) {
				nodes.put(hd, new TreeMap<>());
			}

			if (!nodes.get(hd).containsKey(level)) {
				nodes.get(hd).put(level, new ArrayList<>());
			}

			nodes.get(hd).get(level).add(frontNode.data);

			if (frontNode.left != null) {
				q.offer(new Triplet(frontNode.left, hd - 1, level + 1));
			}
			if (frontNode.right != null) {
				q.offer(new Triplet(frontNode.right, hd + 1, level + 1));
			}
		}

		for (TreeMap<Integer, ArrayList<Integer>> levels : nodes.values()) {
			for (ArrayList<Integer> list : levels.values()) {
				ans.add(list);
			}
		}
		return ans;
	}
}
