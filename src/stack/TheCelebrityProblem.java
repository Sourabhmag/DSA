package stack;

import java.util.Stack;

/**
 * @author smagdum
 * Problem - https://www.geeksforgeeks.org/problems/the-celebrity-problem/1
 * Video 57
 */
public class TheCelebrityProblem {
	public int celebrity(int mat[][]) {
		// code here
		int n = mat.length;
		Stack<Integer> stack = new Stack<>();
		for (int i = 0; i < n; i++) {
			stack.push(i);
		}

		while (stack.size() > 1) {
			int a = stack.pop();
			int b = stack.pop();

			if (mat[a][b] == 1) {
				stack.push(b);
			} else {
				stack.push(a);
			}
		}

		int ans = stack.pop();

		for (int i = 0; i < n; i++) {
			if (mat[ans][i] == 1) {
				return -1;
			}
		}

		for (int i = 0; i < n; i++) {
			if (mat[i][ans] == 0 && ans != i) {
				return -1;
			}
		}

		return ans;
	}
}
