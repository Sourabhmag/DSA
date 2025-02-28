package tree;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import java.util.Queue;

/**
 * @author smagdum
 * Problem - https://www.geeksforgeeks.org/problems/zigzag-tree-traversal/1
 * Video 64
 */
public class ZigZagTreeTraversal {
	ArrayList<Integer> zigZagTraversal(Node root) {

		ArrayList<Integer> res = new ArrayList<>();

		if (root == null) {
			return res;
		}
		Queue<Node> queue = new LinkedList<>();
		queue.offer(root);
		boolean isLeftToRight = true;
		while (!queue.isEmpty()) {
			int size = queue.size();

			ArrayList<Integer> ans = new ArrayList<>(Collections.nCopies(size, 0));
			for (int i = 0; i < size; i++) {
				Node node = queue.poll();
				int index = isLeftToRight ? i : size - i - 1;
				ans.set(index, node.data);

				if (node.left != null) {
					queue.offer(node.left);
				}
				if (node.right != null) {
					queue.offer(node.right);
				}
			}
			isLeftToRight = !isLeftToRight;
			res.addAll(ans);
		}
		return res;
	}
}
