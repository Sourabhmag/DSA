package string;

/**
 * @author smagdum
 * Problem - https://www.naukri.com/code360/problems/check-if-the-string-is-a-palindrome_1062633?utm_source=youtube&utm_medium=affiliate&utm_campaign=love_babbar_5
 * Video 22
 */
public class CheckIfTheStringIsPalindrome {
	public static boolean checkPalindrome(String result) {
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
