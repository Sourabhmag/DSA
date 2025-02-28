package tree;

import java.util.ArrayList;

/**
 * @author smagdum
 * Problem - https://www.geeksforgeeks.org/problems/k-sum-paths/1
 * Video 65
 */
public class KSumPaths {
	int paths = 0;

	public void getPaths(Node node, int k, ArrayList<Integer> list) {
		if (node == null) {
			return;
		}

		list.add(node.data);
		getPaths(node.left, k, list);
		getPaths(node.right, k, list);

		int sum = 0;
		// System.out.println(list);
		for (int i = list.size() - 1; i >= 0; i--) {
			sum += list.get(i);
			if (sum == k) {
				paths++;
			}
		}
		list.remove(list.size() - 1);

	}

	public int sumK(Node root, int k) {

		getPaths(root, k, new ArrayList<>());
		return paths;
	}
}
