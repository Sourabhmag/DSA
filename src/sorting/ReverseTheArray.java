package sorting;

import java.util.ArrayList;

/**
 * @author smagdum
 * Problem - https://www.naukri.com/code360/problems/reverse-the-array_1262298?utm_source=youtube&utm_medium=affiliate&utm_campaign=love_babbar_codestudio3
 * Sample Input 1:
 * 2
 * 6 3
 * 1 2 3 4 5 6
 * 5 2
 * 10 9 8 7 6
 * Sample Output 1:
 * 1 2 3 4 6 5
 * 10 9 8 6 7
 * Explanation 1:
 * For the first test case, 
 * Considering 0-based indexing we have M = 3 so the 
 * subarray[M+1 … N-1] has to be reversed.
 * Therefore the required output will be {1, 2, 3, 4, 6, 5}.
 *
 * For the second test case, 
 * Considering 0-based indexing we have M = 2 so the 
 * subarray[M+1 … N-1] has to be reversed.
 * Therefore the required output will be {10, 9, 8, 6, 7}.
 * Video 20
 */
public class ReverseTheArray {
	public static void reverseArray(ArrayList<Integer> arr, int m) {
		int start = m + 1;
		int end = arr.size() - 1;
		while (start <= end) {
			int temp = arr.get(start);
			arr.set(start, arr.get(end));
			arr.set(end, temp);
			start++;
			end--;
		}
	}
}
