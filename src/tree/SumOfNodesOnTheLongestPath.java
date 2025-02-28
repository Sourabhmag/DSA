package tree;

/**
 * @author smagdum
 * Problem - https://www.geeksforgeeks.org/problems/sum-of-the-longest-bloodline-of-a-tree/1
 * Video 65
 */
public class SumOfNodesOnTheLongestPath {
	long prevSum = Long.MIN_VALUE;
	long prevLength = Long.MIN_VALUE;

	private void getLength(Node node, long length, long sum) {
		sum += node.data;

		if (node.left == null && node.right == null) {
			if (length > prevLength) {
				prevSum = sum;
				prevLength = length;
			} else if (length == prevLength && sum > prevSum) {
				prevSum = sum;
			}
			return;
		}

		if (node.left != null) {
			getLength(node.left, length + 1, sum);
		}

		if (node.right != null) {
			getLength(node.right, length + 1, sum);
		}
	}

	public int sumOfLongRootToLeafPath(Node root) {
		if (root == null) {
			return 0;
		}

		getLength(root, 0, 0);
		return (int) prevSum;
	}
}
