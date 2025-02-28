package tree;

import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.Map;
import java.util.Queue;
import java.util.Set;

/**
 * @author smagdum
 * Problem - https://www.geeksforgeeks.org/problems/burning-tree/1
 * Video 67
 */
public class BurningTree {
	public static Node getParentChildMapping(Map<Node, Node> parentMap, Node root, int target) {
		if (root == null) {
			return null;
		}

		Node targetNode = null;
		Queue<Node> queue = new LinkedList<>();
		parentMap.put(root, null);
		queue.offer(root);

		while (!queue.isEmpty()) {
			Node node = queue.poll();
			if (node.data == target) {
				targetNode = node;
			}

			if (node.left != null) {
				parentMap.put(node.left, node);
				queue.offer(node.left);
			}

			if (node.right != null) {
				parentMap.put(node.right, node);
				queue.offer(node.right);
			}
		}

		return targetNode;
	}

	public static int burnTree(Node root, Map<Node, Node> parentMap) {
		Set<Node> visited = new HashSet<>();
		Queue<Node> queue = new LinkedList<>();
		int ans = 0;
		queue.offer(root);

		while (!queue.isEmpty()) {
			boolean flag = false;
			int size = queue.size();
			for (int i = 0; i < size; i++) {
				Node node = queue.poll();
				visited.add(node);
				if (node.left != null && !visited.contains(node.left)) {
					flag = true;
					visited.add(node.left);
					queue.offer(node.left);
				}

				if (node.right != null && !visited.contains(node.right)) {
					flag = true;
					visited.add(node.right);
					queue.offer(node.right);
				}

				if (parentMap.get(node) != null && !visited.contains(parentMap.get(node))) {
					flag = true;
					visited.add(parentMap.get(node));
					queue.offer(parentMap.get(node));
				}
			}
			if (flag) {
				ans++;
			}
		}

		return ans;
	}

	public static int minTime(Node root, int target) {
		Map<Node, Node> parentMap = new HashMap<>();
		Node targetNode = getParentChildMapping(parentMap, root, target);
		return burnTree(targetNode, parentMap);
	}
}
