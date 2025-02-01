package array_2D;

/**
 * @author smagdum
 * Problem - https://www.naukri.com/code360/problems/print-like-a-wave_893268?utm_source=youtube&utm_medium=affiliate&utm_campaign=love_babbar_6
 * Video 23
 */
public class PrintLikeAWave {
	public static int[] wavePrint(int arr[][], int nRows, int mCols) {

		int i = 0;
		int result[] = new int[nRows * mCols];
		int ptr = 0;
		while (i < mCols) {
			if (i % 2 == 0) {
				for (int j = 0; j < nRows; j++) {
					result[ptr++] = arr[j][i];
				}
			} else {
				for (int j = nRows - 1; j >= 0; j--) {
					result[ptr++] = arr[j][i];
				}
			}
			i++;
		}
		return result;
	}
}
