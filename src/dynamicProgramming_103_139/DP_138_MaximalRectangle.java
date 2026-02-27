package dynamicProgramming_103_139;

/**
 * @author smagdum
 * Video - 138
 * Problem - https://leetcode.com/problems/maximal-rectangle/
 */
public class DP_138_MaximalRectangle {
	private int largestRectangleArea2(int[] heights) {
		if (heights == null || heights.length == 0)
			return 0;

		int maxArea = 0;
		int[] stack = new int[heights.length + 1];
		int top = -1;

		for (int i = 0; i <= heights.length; i++) {
			int h = (i == heights.length) ? 0 : heights[i];
			while (top >= 0 && h < heights[stack[top]]) {
				int height = heights[stack[top--]];
				int width = top == -1 ? i : i - stack[top] - 1;
				maxArea = Math.max(maxArea, height * width);
			}
			stack[++top] = i;
		}

		return maxArea;
	}

	public int maximalRectangle(char[][] matrix) {
		int max = Integer.MIN_VALUE;
		int n = matrix[0].length;

		int arr[] = new int[n];
		for (int i = 0; i < matrix.length; i++) {
			for (int j = 0; j < matrix[0].length; j++) {

				if (matrix[i][j] == '1') {
					arr[j]++;
				} else {
					arr[j] = 0;
				}
			}

			int he = largestRectangleArea2(arr);
			// print(arr);
			// System.out.println("i = "+i+" height = "+he);
			max = Math.max(max, he);
		}
		return max;
	}
}
