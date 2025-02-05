package arrays;

import java.util.ArrayList;

/**
 * @author smagdum 
 * Problem -
 *         https://www.naukri.com/code360/problems/intersection-of-2-arrays_1082149?source=youtube&campaign=love_babbar_codestudio1&utm_source=youtube&utm_medium=affiliate&utm_campaign=love_babbar_codestudio1
 * 
 */
public class IntersectionOf_2_SortedArrays {
	public static ArrayList<Integer> findArrayIntersection(ArrayList<Integer> arr1, int n, ArrayList<Integer> arr2,
			int m) {
		ArrayList<Integer> res = new ArrayList<>();
		int i = 0, j = 0;
		while (i < n && j < m) {
			if (arr1.get(i).equals(arr2.get(j))) {
				res.add(arr1.get(i));
				i++;
				j++;
			} else if (arr1.get(i) > arr2.get(j)) {
				j++;
			} else {
				i++;
			}
		}
		return res;
	}
}
