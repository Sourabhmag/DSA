package array_2D;

/**
 * @author smagdum
 * Problem - https://leetcode.com/problems/search-a-2d-matrix-ii/
 * Video 23
 */
public class SearchIn2DMatrix {
	public boolean searchMatrix(int[][] matrix, int target) {
		int row = matrix.length;
		int col = matrix[0].length;

		int r = 0;
		int c = col - 1;

		while (c >= 0 && r < row) {
			if (matrix[r][c] == target) {
				return true;
			} else if (matrix[r][c] < target) {
				r++;
			} else {
				c--;
			}
		}
		return false;
	}
}
