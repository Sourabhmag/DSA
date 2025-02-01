package string;

/**
 * @author smagdum
 * Problem - https://leetcode.com/problems/remove-all-occurrences-of-a-substring/
 * Video 22
 */
public class RemoveAllOccurrencesOfASubstring {
	public String removeOccurrences(String s, String part) {
		StringBuilder sb = new StringBuilder(s);
		int index = sb.indexOf(part);
		while (index != -1) {
			sb.delete(index, index + part.length());
			index = sb.indexOf(part);
		}
		return sb.toString();
	}
}
