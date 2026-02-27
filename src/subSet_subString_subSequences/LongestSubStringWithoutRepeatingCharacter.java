package subSet_subString_subSequences;

import java.util.HashSet;
import java.util.Set;

/**
 * @author smagdum
 * Problem - https://leetcode.com/problems/longest-substring-without-repeating-characters/description/
 */
public class LongestSubStringWithoutRepeatingCharacter {
	public int lengthOfLongestSubstring(String s) {
		Set<Character> set = new HashSet<>();
		int count = 0;
		int max = Integer.MIN_VALUE;
		int n = s.length();
		if (n == 0 || n == 1) {
			return n;
		}

		for (int i = 0; i < n; i++) {
			for (int j = i; j < n; j++) {
				char ch = s.charAt(j);
				if (set.add(ch)) {
					count++;
				} else {
					max = Math.max(count, max);
					count = 0;
					set = new HashSet<>();
					break;
				}
			}
		}
		return max;
	}
}
