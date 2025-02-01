package string;

/**
 * @author smagdum
 * Problem - https://leetcode.com/problems/valid-palindrome/
 * Video 22
 */
public class ValidPalindrome {
	public boolean isPalindrome(String result) {
		String str = result.replaceAll("[^a-zA-Z0-9]", "");
		int n = str.length();
		int s = 0;
		int e = n - 1;

		while (s <= e) {
			if (Character.toUpperCase(str.charAt(s)) != Character.toUpperCase(str.charAt(e))) {
				return false;
			}
			s++;
			e--;
		}
		return true;
	}
}
