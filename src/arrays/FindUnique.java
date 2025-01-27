package arrays;

/**
 * @author smagdum
 * Problem - https://www.naukri.com/code360/problems/find-unique_625159?source=youtube&campaign=love_babbar_codestudio1&utm_source=youtube&utm_medium=affiliate&utm_campaign=love_babbar_codestudio1
 * Sample - 
 * 			Sample Input 1:
 * 			1
 * 			7
 * 			2 3 1 6 3 6 2
 * 			Sample Output 1:
 * 			1
 * Explanation - 
 * 				The array is [2, 3, 1, 6, 3, 6, 2]. Here, the numbers 2, 3, and 6 are present twice, 
 * 				and the number 1 is present only once. So, the unique number in this array is 1.
 */
public class FindUnique {
	public static int findUnique(int[] arr) {
		int ans = arr[0];
		for (int i = 1; i < arr.length; i++) {
			ans = ans ^ arr[i];
		}
		return ans;
	}
}
