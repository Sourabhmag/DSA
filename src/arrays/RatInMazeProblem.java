package arrays;

import java.util.ArrayList;
import java.util.Collections;

/**
 * @author smagdum
 * Problem - https://www.geeksforgeeks.org/problems/rat-in-a-maze-problem/1
 * Video 40
 */
public class RatInMazeProblem {
	public boolean isSafe(int i, int j, int n, ArrayList<ArrayList<Integer>> mat) {
		if (i >= 0 && i < n && j >= 0 && j < n && mat.get(i).get(j) == 1) {
			return true;
		}
		return false;
	}

	public void solve(ArrayList<ArrayList<Integer>> mat, int i, int j, ArrayList<String> ans, StringBuilder res,
			int n) {

		if (i == n - 1 && j == n - 1) {
			String str = res.toString();
			ans.add(str);
			return;
		}

		mat.get(i).set(j, 0);
		// down
		int row = i + 1;
		int col = j;

		if (isSafe(row, col, n, mat)) {
			res.append("D");
			solve(mat, row, col, ans, res, n);
			res.deleteCharAt(res.length() - 1);
		}

		row = i;
		col = j + 1;
		if (isSafe(row, col, n, mat)) {
			res.append("R");
			solve(mat, row, col, ans, res, n);
			res.deleteCharAt(res.length() - 1);
		}

		row = i - 1;
		col = j;
		if (isSafe(row, col, n, mat)) {
			res.append("U");
			solve(mat, row, col, ans, res, n);
			res.deleteCharAt(res.length() - 1);
		}

		row = i;
		col = j - 1;
		if (isSafe(row, col, n, mat)) {
			res.append("L");
			solve(mat, row, col, ans, res, n);
			res.deleteCharAt(res.length() - 1);
		}

		mat.get(i).set(j, 1);
	}

	public ArrayList<String> findPath(ArrayList<ArrayList<Integer>> mat) {
		// code here
		ArrayList<String> ans = new ArrayList<>();
		solve(mat, 0, 0, ans, new StringBuilder(), mat.size());
		Collections.sort(ans);
		return ans;
	}
}
