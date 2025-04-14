package array_2D;

/**
 * @author smagdum
 * Problem - https://leetcode.com/problems/range-sum-query-2d-immutable/
 */
public class RangeSumQuery2DImmutable {
	int arr[][];

	public RangeSumQuery2DImmutable(int[][] matrix) {
		int m = matrix.length;
		int n = matrix[0].length;

		for (int i = 1; i < n; i++) {
			matrix[0][i] += matrix[0][i - 1];
		}

		for (int i = 1; i < m; i++) {
			matrix[i][0] += matrix[i - 1][0];
		}

		for (int i = 1; i < m; i++) {
			for (int j = 1; j < n; j++) {
				matrix[i][j] += (matrix[i - 1][j] + matrix[i][j - 1] - matrix[i - 1][j - 1]);
			}
		}
		arr = matrix;
	}

	public int sumRegion(int row1, int col1, int row2, int col2) {
		int sum = arr[row2][col2];
		if (row1 != 0) {
			sum -= arr[row1 - 1][col2];
		}

		if (col1 != 0) {
			sum -= arr[row2][col1 - 1];
		}

		if (row1 != 0 && col1 != 0) {
			sum += arr[row1 - 1][col1 - 1];
		}
		return sum;
	}
}
