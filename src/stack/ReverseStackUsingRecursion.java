package stack;

import java.util.Stack;

/**
 * @author smagdum
 * Problem - https://www.naukri.com/code360/problems/reverse-stack-using-recursion_631875?topList=love-babbar-dsa-sheet-problems&leftPanelTab=0%3Fsource%3Dyoutube&campaign=Lovebabbarcodestudio&utm_source=youtube&utm_medium=affiliate&utm_campaign=Lovebabbarcodestudio
 * Video 55
 */
public class ReverseStackUsingRecursion {
	public static void insertAtBottom(Stack<Integer> stack, int x) {
		if (stack.isEmpty()) {
			stack.push(x);
			return;
		}

		int num = stack.peek();
		stack.pop();
		insertAtBottom(stack, x);
		stack.push(num);
	}

	public static void reverseStack(Stack<Integer> stack) {
		if (stack.isEmpty()) {
			return;
		}

		int num = stack.peek();
		stack.pop();
		reverseStack(stack);
		insertAtBottom(stack, num);
	}
}
