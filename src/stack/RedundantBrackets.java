package stack;

import java.util.Stack;

/**
 * @author smagdum
 * Problem - https://www.naukri.com/code360/problems/redundant-brackets_975473?leftPanelTab=0%3Fsource%3Dyoutube&campaign=Lovebabbarcodestudio&utm_source=youtube&utm_medium=affiliate&utm_campaign=Lovebabbarcodestudio
 * Video 55
 */
public class RedundantBrackets {
	public static boolean findRedundantBrackets(String s) {
		Stack<Character> stack = new Stack<>();
		for (int i = 0; i < s.length(); i++) {
			char ch = s.charAt(i);
			if (ch == '(' || ch == '+' || ch == '-' || ch == '*' || ch == '/') {
				stack.push(ch);
			} else {
				if (ch == ')' && stack.peek() == '(') {
					return true;
				} else if (ch == ')') {
					while (stack.peek() != '(') {
						stack.pop();
					}
					stack.pop();
				}
			}
		}
		return false;
	}
}
