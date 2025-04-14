package array_2D;

/**
 * @author smagdum
 * Problem - https://www.geeksforgeeks.org/problems/addition-of-submatrix5835/1?itm_source=geeksforgeeks&itm_medium=article&itm_campaign=practice_card
 */
public class AdditionOfSubmatrix {
	long subMatrixSum(int arr[][], int n, int m, int x1, int y1, int x2, int y2) {
		for (int i = 1; i < m; i++) {
			arr[0][i] += arr[0][i - 1];
		}

		for (int i = 1; i < n; i++) {
			arr[i][0] += arr[i - 1][0];
		}

		for (int i = 1; i < n; i++) {
			for (int j = 1; j < m; j++) {
				arr[i][j] += arr[i - 1][j] + arr[i][j - 1] - arr[i - 1][j - 1];
			}
		}

		// Adjusting for 1-based index
		x1--;
		y1--;
		x2--;
		y2--;

		// Fetch the sum using prefix sum technique
		long result = arr[x2][y2];

		if (x1 > 0)
			result -= arr[x1 - 1][y2];
		if (y1 > 0)
			result -= arr[x2][y1 - 1];
		if (x1 > 0 && y1 > 0)
			result += arr[x1 - 1][y1 - 1];

		return result;
	}
}
