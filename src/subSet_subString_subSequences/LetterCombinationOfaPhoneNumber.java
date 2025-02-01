package subSet_subString_subSequences;

import java.util.ArrayList;
import java.util.List;

/**
 * @author smagdum
 * Problem - https://leetcode.com/problems/letter-combinations-of-a-phone-number/
 * Video 38
 */
public class LetterCombinationOfaPhoneNumber {
	public void solve(String digits, int index, StringBuilder output, List<String> ans, String mappings[]) {
		if (index >= digits.length()) {
			ans.add(output.toString());
			return;
		}

		int digit = digits.charAt(index) - '0';
		String str = mappings[digit];

		for (int i = 0; i < str.length(); i++) {
			output.append(str.charAt(i));
			solve(digits, index + 1, output, ans, mappings);
			output.deleteCharAt(output.length() - 1);
		}
	}

	public List<String> letterCombinations(String digits) {
		List<String> ans = new ArrayList<>();
		if (digits.length() == 0) {
			return ans;
		}
		String mappings[] = { "", "", "abc", "def", "ghi", "jkl", "mno", "pqrs", "tuv", "wxyz" };
		StringBuilder output = new StringBuilder();
		solve(digits, 0, output, ans, mappings);
		return ans;
	}
}
