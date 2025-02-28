package tree;

/**
 * @author smagdum
 * Problem - https://www.geeksforgeeks.org/problems/determine-if-two-trees-are-identical/1
 * Video 63
 */
public class IdenticalTrees {
	boolean isIdentical(Node r1, Node r2) {
		if (r1 == null && r2 == null) {
			return true;
		}

		if (r1 == null)
			return false;
		if (r2 == null)
			return false;
		if (r1.data != r2.data)
			return false;

		boolean left = isIdentical(r1.left, r2.left);
		boolean right = isIdentical(r1.right, r2.right);

		return left && right;
	}
}
