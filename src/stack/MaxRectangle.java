package stack;

import java.util.Stack;

/**
 * @author smagdum 
 * Problem - https://www.geeksforgeeks.org/problems/max-rectangle/1 
 * Video 57
 */
public class MaxRectangle {
	static int[] getLeft(int arr[], int n) {
		Stack<Integer> stack = new Stack<>();
		int res[] = new int[n];

		for (int i = 0; i < n; i++) {
			while (!stack.isEmpty() && arr[stack.peek()] >= arr[i]) {
				stack.pop();
			}

			if (stack.isEmpty()) {
				res[i] = 0;
			} else {
				res[i] = stack.peek() + 1;
			}
			stack.push(i);
		}
		return res;
	}

	static int[] getRight(int arr[], int n) {
		Stack<Integer> stack = new Stack<>();
		int res[] = new int[n];

		for (int i = n - 1; i >= 0; i--) {
			while (!stack.isEmpty() && arr[stack.peek()] >= arr[i]) {
				stack.pop();
			}

			if (stack.isEmpty()) {
				res[i] = n - 1;
			} else {
				res[i] = stack.peek() - 1;
			}
			stack.push(i);
		}
		return res;
	}

	static int getMaxArea(int arr[], int n) {
		int prev[] = getLeft(arr, n);
		int next[] = getRight(arr, n);

		int maxArea = Integer.MIN_VALUE;
		for (int i = 0; i < n; i++) {
			int w = next[i] - prev[i] + 1;
			int area = arr[i] * w;
			maxArea = Math.max(area, maxArea);
		}
		return maxArea;
	}

	static int maxArea(int mat[][]) {
		int n = mat.length;
		int m = mat[0].length;
		int maxArea = getMaxArea(mat[0], m);

		for (int i = 1; i < n; i++) {
			for (int j = 0; j < m; j++) {
				if (mat[i][j] == 1) {
					mat[i][j] += mat[i - 1][j];
				}
			}
			maxArea = Math.max(maxArea, getMaxArea(mat[i], m));
		}
		return maxArea;
	}
}
