package stack;

import java.util.ArrayList;
import java.util.Stack;

/**
 * @author smagdum
 * Problem - https://www.naukri.com/code360/problems/delete-middle-element-from-stack_985246?leftPanelTab=0%3Fsource%3Dyoutube&campaign=Lovebabbarcodestudio&utm_source=youtube&utm_medium=affiliate&utm_campaign=Lovebabbarcodestudio
 * Video 55
 */
public class DeleteMiddleElementFromStack {
	
	/*
	 * Approach 2
	 */
	public static void solve(Stack<Integer> inputStack, int count, int size) {
		if (count == size / 2) {
			inputStack.pop();
			return;
		}

		int num = inputStack.pop();
		solve(inputStack, count + 1, size);
		inputStack.push(num);
	}

	public static void deleteMiddle2(Stack<Integer> inputStack, int N) {

		if ((N & 1) == 1) {
			solve(inputStack, 0, N);
		} else {
			solve(inputStack, 1, N);
		}
	}

	/*
	 * Approach 1
	 */
	public static void deleteMiddle1(Stack<Integer> inputStack, int N) {
		if (N == 0) {
			return;
		}
		int num = N / 2;
		if ((N & 1) == 0) {
			num--;
		}
		ArrayList<Integer> list = new ArrayList<>();
		for (int i = 0; i < num; i++) {
			int val = inputStack.pop();
			list.add(val);
		}

		inputStack.pop();

		for (int i = list.size() - 1; i >= 0; i--) {
			inputStack.push(list.get(i));
		}
	}
}
