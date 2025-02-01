package string;

/**
 * @author smagdum
 * Problem - https://leetcode.com/problems/remove-all-adjacent-duplicates-in-string/
 * Input: s = "abbaca"
 * Output: "ca"
 * Explanation: 
 * 			For example, in "abbaca" we could remove "bb" since the letters are adjacent and equal, 
 * 			and this is the only possible move.  The result of this move is that the string is "aaca", 
 * 			of which only "aa" is possible, so the final string is "ca".
 * Video 22
 */
public class RemoveAllAdjacentDuplicatesInString {
	public String removeDuplicates(String s) {
		StringBuilder sb = new StringBuilder(s);
		int i = 1;
		while (i < sb.length()) {
			if (sb.charAt(i) == sb.charAt(i - 1)) {
				sb.deleteCharAt(i);
				sb.deleteCharAt(i - 1);
				if (i > 2) {
					i -= 2;
				} else {
					i = 1;
				}
			} else {
				i++;
			}
		}
		return sb.toString();
	}
}
