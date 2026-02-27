package stack;

import java.util.Stack;

/**
 * @author smagdum
 * Problem - https://www.geeksforgeeks.org/problems/the-celebrity-problem/1
 * Video 57
 */
public class CelebrityProblem {
	public int celebrity(int mat[][]) {
		Stack<Integer> stack = new Stack<>();
		int n = mat.length;

		for (int i = 0; i < n; i++) {
			stack.push(i);
		}

		while (stack.size() > 1) {
			int i = stack.pop();
			int j = stack.pop();

			if (mat[i][j] == 0 && mat[j][i] == 1) {
				stack.push(i);
			}

			if (mat[i][j] == 1 && mat[j][i] == 0) {
				stack.push(j);
			}
		}

		if (stack.isEmpty()) {
			return -1;
		}
		int potentialCandidate = stack.peek();
		for (int i = 0; i < n; i++) {
			if (i != potentialCandidate && mat[potentialCandidate][i] == 1) {
				return -1;
			}

			if (i != potentialCandidate && mat[i][potentialCandidate] == 0) {
				return -1;
			}
		}
		return potentialCandidate;
	}
}
