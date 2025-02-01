package string;

/**
 * @author smagdum
 * Problem - https://leetcode.com/problems/reverse-string/
 * Video 22
 */
public class ReverseString {
	public void reverseString(char[] s) {
		int n = s.length;
		int start = 0;
		int end = n - 1;

		while (start <= end) {
			char c = s[start];
			s[start++] = s[end];
			s[end--] = c;
		}
	}
}
