package stack;

import java.util.Stack;

/**
 * @author smagdum
 * Problem - https://www.naukri.com/code360/problems/design-a-stack-that-supports-getmin-in-o-1-time-and-o-1-extra-space_842465?topList=love-babbar-dsa-sheet-problems%3Fsource%3Dyoutube&campaign=Codestudio_Lovebabbar&utm_source=youtube&utm_medium=affiliate&utm_campaign=Codestudio_Lovebabbar
 * Video 59
 * Design a stack that supports getMin() in O(1) time and O(1) extra space
 */
public class DesignStack {
	static class SpecialStack {
		Stack<Integer> stack;
		int min;

		SpecialStack() {
			stack = new Stack<>();
			min = 0;
		}

		void push(int data) {
			if (stack.isEmpty()) {
				stack.push(data);
				min = data;
			} else {
				if (data < min) {
					int val = 2 * data - min;
					stack.push(val);
					min = data;
				} else {
					stack.push(data);
				}
			}
		}

		int pop() {
			if (stack.isEmpty()) {
				return -1;
			}

			if (stack.peek() < min) {
				int temp = min;
				int val = 2 * min - stack.pop();
				min = val;
				return temp;
			} else {
				return stack.pop();
			}
		}

		int top() {
			if (stack.isEmpty()) {
				return -1;
			}

			if (stack.peek() < min) {
				return min;
			}
			return stack.peek();
		}

		int getMin() {
			return min;
		}
	}
}
