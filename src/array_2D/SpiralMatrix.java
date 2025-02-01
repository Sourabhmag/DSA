package array_2D;

import java.util.ArrayList;
import java.util.List;

/**
 * @author smagdum
 * Problem - https://leetcode.com/problems/spiral-matrix/
 * Video 23
 */
public class SpiralMatrix {
	public List<Integer> spiralOrder(int[][] matrix) {
		List<Integer> list = new ArrayList<>();

		int row = matrix.length;
		int col = matrix[0].length;
		int count = 0;
		int total = row * col;

		int startingRow = 0;
		int startingCol = 0;
		int endingRow = row - 1;
		int endingCol = col - 1;

		while (count < total) {
			for (int i = startingCol; i <= endingCol && count < total; i++) {
				list.add(matrix[startingRow][i]);
				count++;
			}

			startingRow++;

			for (int i = startingRow; i <= endingRow && count < total; i++) {
				list.add(matrix[i][endingCol]);
				count++;
			}

			endingCol--;
			for (int i = endingCol; i >= startingCol && count < total; i--) {
				list.add(matrix[endingRow][i]);
				count++;
			}
			endingRow--;
			for (int i = endingRow; i >= startingRow && count < total; i--) {
				list.add(matrix[i][startingCol]);
				count++;
			}
			startingCol++;

		}
		return list;
	}
}
