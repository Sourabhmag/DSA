package stack;

import java.util.Stack;

/**
 * @author smagdum
 * Problem - https://leetcode.com/problems/largest-rectangle-in-histogram/
 * Video 56
 */
public class LargestRectangleInHistogram {

	/*
	 * Approach 2
	 * TC - O(n)
	 * SC - O(n)
	 * More efficient than 1st approach
	 */
	public int largestRectangleArea2(int[] heights) {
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

	/*
	 * Approach 1 
	 * TC - O(n) 
	 * SC - O(n)
	 */
	public int[] nextSmallestElementIndex(int[] heights, int n) {
		int[] nextSmallestElemetsIndex = new int[n];
		Stack<Integer> stack = new Stack<>();
		stack.push(-1);
		for (int i = n - 1; i >= 0; i--) {
			while (stack.peek() != -1 && heights[stack.peek()] >= heights[i]) {
				stack.pop();
			}

			nextSmallestElemetsIndex[i] = stack.peek();
			stack.push(i);
		}

		return nextSmallestElemetsIndex;
	}

	public int[] prevSmallestElementIndex(int[] heights, int n) {
		int[] prevSmallestElemetsIndex = new int[n];
		Stack<Integer> stack = new Stack<>();
		stack.push(-1);
		for (int i = 0; i < n; i++) {
			while (stack.peek() != -1 && heights[stack.peek()] >= heights[i]) {
				stack.pop();
			}

			prevSmallestElemetsIndex[i] = stack.peek();
			stack.push(i);
		}

		return prevSmallestElemetsIndex;
	}

	public int largestRectangleArea(int[] heights) {

		int n = heights.length;
		if (heights == null || n == 0)
			return 0;
		int[] prevSmallestElemetsIndex = prevSmallestElementIndex(heights, n);
		int[] nextSmallestElemetsIndex = nextSmallestElementIndex(heights, n);

		int area = Integer.MIN_VALUE;
		for (int i = 0; i < n; i++) {

			if (nextSmallestElemetsIndex[i] == -1) {
				nextSmallestElemetsIndex[i] = n;
			}
			int l = heights[i];
			int b = nextSmallestElemetsIndex[i] - prevSmallestElemetsIndex[i] - 1;
			int newArea = l * b;
			area = Math.max(area, newArea);
		}
		return area;
	}
}
