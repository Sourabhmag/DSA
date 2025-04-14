package array_2D;

/**
 * @author smagdum
 * Problem - https://leetcode.com/problems/rotate-image/
 * Video 23
 * 
 * How to approach to this question
 * 1) Do transpose of the matrix
 * 2) Then reverse every row.
 * 
 * 1 2 3
 * 4 5 6
 * 7 8 9
 * 
 * 	1  2  3    Transpose       1  4  7      Reverse      7  4  1
 *  4  5  6  ==============>   2  5  8     ==========>>  8  5  2
 *	7  8  9					   3  6  9      each row     9  6  3
 */
public class RotateImage {
	public void rotate(int[][] matrix) {
		int n = matrix.length;
		for (int i = 0; i < n; i++) {
			for (int j = i + 1; j < n; j++) {
				int temp = matrix[i][j];
				matrix[i][j] = matrix[j][i];
				matrix[j][i] = temp;
			}
		}

		for (int i = 0; i < n; i++) {
			for (int j = 0; j < n / 2; j++) {
				int temp = matrix[i][j];
				matrix[i][j] = matrix[i][n - j - 1];
				matrix[i][n - j - 1] = temp;
			}
		}
	}
}
