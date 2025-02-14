package stack;

import java.util.Stack;

/**
 * @author smagdum
 * Problem - https://www.naukri.com/code360/problems/valid-parenthesis_795104?topList=love-babbar-dsa-sheet-problems&leftPanelTab=0%3Fsource%3Dyoutube&campaign=Lovebabbarcodestudio&utm_source=youtube&utm_medium=affiliate&utm_campaign=Lovebabbarcodestudio
 * Video 55
 */
public class ValidParentheses {
	public static boolean isValidParenthesis(String s) {

		Stack<Character> stack = new Stack<>();

		for (int i = 0; i < s.length(); i++) {
			char ch = s.charAt(i);

			if (stack.isEmpty() && (s.charAt(i) == '}' || s.charAt(i) == ')' || s.charAt(i) == ']')) {
				return false;
			}
			if (ch == '{' || ch == '(' || ch == '[') {
				stack.push(ch);
			} else if (stack.peek() == '{' && ch == '}' || stack.peek() == '[' && ch == ']'
					|| stack.peek() == '(' && ch == ')') {
				stack.pop();
			}
		}

		return stack.isEmpty();
	}
}
