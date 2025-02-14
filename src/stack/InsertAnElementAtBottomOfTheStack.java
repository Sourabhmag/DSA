package stack;

import java.util.Stack;

/**
 * @author smagdum
 * Problem - https://www.naukri.com/code360/problems/insert-an-element-at-its-bottom-in-a-given-stack_1171166?topList=love-babbar-dsa-sheet-problems&leftPanelTab=0%3Fsource%3Dyoutube&campaign=Lovebabbarcodestudio&utm_source=youtube&utm_medium=affiliate&utm_campaign=Lovebabbarcodestudio
 * Video 55
 */
public class InsertAnElementAtBottomOfTheStack {
	public static void solve(Stack<Integer> myStack, int x) {
		if (myStack.isEmpty()) {
			myStack.push(x);
			return;
		}

		int num = myStack.peek();
		myStack.pop();
		solve(myStack, x);
		myStack.push(num);
	}

	public static Stack<Integer> pushAtBottom(Stack<Integer> myStack, int x) {
		solve(myStack, x);
		return myStack;
	}
}
