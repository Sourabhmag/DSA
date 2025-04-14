package subSet_subString_subSequences;

import java.util.ArrayList;
import java.util.List;

/**
 * @author smagdum
 * Problem - https://leetcode.com/problems/generate-parentheses/?ref=bosscoder-academy-2.ghost.io
 */
public class GenerateParantheses {
	private void solution(int n, List<String> res, StringBuilder str, int count, int openCount, int closeCount) {
		if (count == 2 * n && openCount == closeCount) {
			String ans = str.toString();
			res.add(ans);
			return;
		}
		if (count >= 2 * n) {
			return;
		}
		if (openCount < n) {
			str.append('(');
			solution(n, res, str, count + 1, openCount + 1, closeCount);
			str.deleteCharAt(str.length() - 1);
		}
		if (openCount > closeCount) {
			str.append(')');
			solution(n, res, str, count + 1, openCount, closeCount + 1);
			str.deleteCharAt(str.length() - 1);
		}
	}

	public List<String> generateParenthesis(int n) {
		List<String> res = new ArrayList<>();
		StringBuilder str = new StringBuilder();

		solution(n, res, str, 0, 0, 0);
		return res;
	}
}
