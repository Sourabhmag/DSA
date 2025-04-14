package array_2D;

/**
 * @author smagdum
 * Problem - https://www.geeksforgeeks.org/submatrix-sum-queries/?ref=bosscoder-academy-2.ghost.io
 */
public class SubmatrixSumQueries {
	public int getSum(int arr[][], int startRowIndex, int startColIndex, int endRowIndex, int endColIndex) {

		int rows = arr.length;
		int cols = arr[0].length;

		for (int i = 1; i < cols; i++) {
			arr[0][i] = arr[0][i - 1] + arr[0][i];
		}

		for (int i = 1; i < rows; i++) {
			arr[i][0] = arr[i - 1][0] + arr[i][0];
		}

		for (int i = 1; i < rows; i++) {
			for (int j = 1; j < cols; j++) {
				arr[i][j] = arr[i - 1][j] + arr[i][j - 1] - arr[i - 1][j - 1];
			}
		}

		return arr[endRowIndex][endColIndex];
	}
}
