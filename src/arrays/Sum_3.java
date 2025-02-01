package arrays;

import java.util.ArrayList;
import java.util.Arrays;


/**
 * @author smagdum
 * Problem - https://www.naukri.com/code360/problems/triplets-with-given-sum_893028?source=youtube&campaign=LoveBabbar_Codestudiovideo1&utm_source=youtube&utm_medium=affiliate&utm_campaign=LoveBabbar_Codestudiovideo1
 * Sample Input 1:
 * 		1
 * 		5
 * 		10 5 5 5 2
 * 		12
 * Sample Output 1:
 * 		5 5 2
 */
public class Sum_3 {
	public static ArrayList<ArrayList<Integer>> findTriplets(int[] arr, int n, int K) {
		ArrayList<ArrayList<Integer>> result = new ArrayList<>();
		if (n < 3) {
			return result;
		}
		Arrays.sort(arr);
		int i = 0;
		while (i <= n - 3) {

			if (i > 0 && arr[i] == arr[i - 1]) {
				i++;
				continue;
			}
			int j = i + 1, k = n - 1;
			while (j < k) {
				if (arr[i] + arr[j] + arr[k] == K) {
					ArrayList<Integer> triplet = new ArrayList<>();
					triplet.add(arr[i]);
					triplet.add(arr[j]);
					triplet.add(arr[k]);
					result.add(triplet);
					while (j < k && arr[j] == arr[j + 1]) {
						j++;
					}

					while (j < k && arr[k] == arr[k - 1]) {
						k--;
					}
					j++;
					k--;
				} else if (arr[i] + arr[j] + arr[k] < K) {
					j++;
				} else {
					k--;
				}
			}
			i++;
		}
		return result;
	}
}
