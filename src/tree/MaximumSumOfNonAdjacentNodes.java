package tree;

/**
 * @author smagdum
 * Problem - https://www.geeksforgeeks.org/problems/maximum-sum-of-non-adjacent-nodes/1
 * Video 65
 */
public class MaximumSumOfNonAdjacentNodes {
	static class Pair {
		int included;
		int excluded;

		Pair(int included, int excluded) {
			this.included = included;
			this.excluded = excluded;
		}
	}

	static Pair getMax(Node node) {
		if (node == null) {
			return new Pair(0, 0);
		}

		Pair left = getMax(node.left);
		Pair right = getMax(node.right);

		return new Pair(node.data + left.excluded + right.excluded,
				Math.max(left.included, left.excluded) + Math.max(right.included, right.excluded));
	}

	static int getMaxSum(Node root) {
		Pair max = getMax(root);
		return Math.max(max.included, max.excluded);
	}
}
