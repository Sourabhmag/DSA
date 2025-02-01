package arrays;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;


/**
 * @author smagdum
 * Problem - https://www.naukri.com/code360/problems/pair-sum_697295?source=youtube&campaign=love_babbar_codestudio1&utm_source=youtube&utm_medium=affiliate&utm_campaign=love_babbar_codestudio1
 * Sample Input 1:
 * 		5 5
 * 		1 2 3 4 5
 * Sample Output 1:
 * 		1 4
 * 		2 3
 */
public class PairSum {
	public static List<int[]> pairSum(int[] arr, int s) {
		List<int[]> result = new ArrayList<>();
		for (int i = 0; i < arr.length; i++) {
			for (int j = i + 1; j < arr.length; j++) {
				if (arr[i] + arr[j] == s) {
					int array[] = new int[2];
					array[0] = (int) (Math.min(arr[i], arr[j]));
					array[1] = (int) (Math.max(arr[i], arr[j]));
					result.add(array);

				}
			}
		}
		Collections.sort(result, (a, b) -> Integer.compare(a[0], b[0]));
		return result;
	}
}
