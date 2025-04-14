package subSet_subString_subSequences;

import java.util.ArrayList;
import java.util.List;

/**
 * @author smagdum
 * Problem - https://leetcode.com/problems/letter-case-permutation/
 */
public class LetterCasePermutation {
	public void getPermutations(List<String> res, int index, int n, StringBuilder sb) {
		if (index >= n) {
			res.add(sb.toString());
			return;
		}

		char ch = sb.charAt(index);
		if (Character.isLetter(ch)) {
			sb.setCharAt(index, Character.toLowerCase(ch));
			getPermutations(res, index + 1, n, sb);
			sb.setCharAt(index, Character.toUpperCase(ch));
			getPermutations(res, index + 1, n, sb);

		} else {
			getPermutations(res, index + 1, n, sb);
		}
	}

	public List<String> letterCasePermutation(String s) {
		List<String> res = new ArrayList<>();
		getPermutations(res, 0, s.length(), new StringBuilder(s));
		return res;
	}
}
