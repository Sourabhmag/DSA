package stack;

import java.util.Stack;

/**
 * @author smagdum
 * Problem - https://www.naukri.com/code360/problems/sort-a-stack_985275?topList=love-babbar-dsa-sheet-problems&leftPanelTab=0%3Fsource%3Dyoutube&campaign=Lovebabbarcodestudio&utm_source=youtube&utm_medium=affiliate&utm_campaign=Lovebabbarcodestudio
 * Video 55
 */
public class SortAStack {
	public static void insertIntoSortedStack(Stack<Integer> stack, int num) {
		if (stack.isEmpty() || stack.peek() <= num) {
			stack.push(num);
			return;
		}

		int val = stack.pop();
		insertIntoSortedStack(stack, num);
		stack.push(val);
	}

	public static void sortStack(Stack<Integer> stack) {
		if (stack.isEmpty()) {
			return;
		}

		int num = stack.pop();
		sortStack(stack);
		insertIntoSortedStack(stack, num);
	}
}
