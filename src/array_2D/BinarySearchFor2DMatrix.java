package array_2D;

/**
 * @author smagdum
 * Problem - https://leetcode.com/problems/search-a-2d-matrix/
 * Video 23
 */
public class BinarySearchFor2DMatrix {
	public boolean searchMatrix(int[][] matrix, int target) {
		int row = matrix.length;
		int col = matrix[0].length;

		int s = 0;
		int e = row * col - 1;

		while (s <= e) {
			int mid = s + (e - s) / 2;
			int rId = mid / col;
			int cId = mid - (rId * col);
			if (matrix[rId][cId] == target) {
				return true;
			} else if (matrix[rId][cId] < target) {
				s = mid + 1;
			} else {
				e = mid - 1;
			}
		}
		return false;
	}
}
