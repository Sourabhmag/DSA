package arrays;

import java.util.ArrayList;

/**
 * @author smagdum
 * Problem - https://www.naukri.com/code360/problems/duplicate-in-array_893397?source=youtube&campaign=love_babbar_codestudio1&utm_source=youtube&utm_medium=affiliate&utm_campaign=love_babbar_codestudio1
 * Sample Input 1:
 * 	2
 * 	5
 * 	4 2 1 3 1
 * 	7
 * 	6 3 1 5 4 3 2
 * Sample Output 1:
 * 	1
 * 	3
 * Explanation of sample input 1:
 * 		For the first test case, 
 * 			The duplicate integer value present in the array is 1. Hence, the answer is 1 in this case.
 * 		For the second test case,
 * 			The duplicate integer value present in the array is 3. Hence, the answer is 3 in this case.
 */
public class DuplicateInArray {
	public static int findDuplicate(ArrayList<Integer> arr) {
		int n = arr.size() - 1;
		int sumOfnIntegers = n * (n + 1) / 2;
		int sum = 0;
		for (int i = 0; i <= n; i++) {
			sum += arr.get(i);
		}
		return sum - sumOfnIntegers;
	}
}
