package stack;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Stack;

/**
 * @author smagdum
 * Problem - https://www.naukri.com/code360/problems/next-smaller-element_1112581?topList=love-babbar-dsa-sheet-problems&leftPanelTab=0%3Fsource%3Dyoutube&campaign=Lovebabbarcodestudio&utm_source=youtube&utm_medium=affiliate&utm_campaign=Lovebabbarcodestudio
 * Video 56
 */
public class NextSmallerElement {
	static ArrayList<Integer> nextSmallerElement(ArrayList<Integer> arr, int n) {
		Stack<Integer> stack = new Stack<>();
		stack.push(-1);
		ArrayList<Integer> res = new ArrayList<>(Collections.nCopies(n, 0));

		for (int i = n - 1; i >= 0; i--) {
			if (stack.peek() < arr.get(i)) {
				res.set(i, stack.peek());
				stack.push(arr.get(i));
			} else {
				while (stack.peek() >= arr.get(i)) {
					stack.pop();
				}
				res.set(i, stack.peek());
				stack.push(arr.get(i));
			}
		}
		return res;
	}
}
