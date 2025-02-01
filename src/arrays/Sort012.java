package arrays;

/**
 * @author smagdum
 * Problem - https://www.naukri.com/code360/problems/sort-0-1-2_631055?source=youtube&campaign=LoveBabbar_Codestudiovideo1&utm_source=youtube&utm_medium=affiliate&utm_campaign=LoveBabbar_Codestudiovideo1
 * Sample Input 1 :
 * 		2
 * 		6
 * 		0 1 2 2 1 0
 * 		7
 * 		0 1 2 1 2 1 2
 * Sample Output 1 :
 * 		0 0 1 1 2 2
 * 		0 1 1 1 2 2 2
 */
public class Sort012 {
	public static void sort012(int[] arr) {
		int n = arr.length;
		int zeroPos = 0;
		int twoPos = n - 1;

		int curr = 0;
		while (curr <= twoPos) {
			if (arr[curr] == 0) {
				swap(arr, curr, zeroPos++);
				curr++;
			} else if (arr[curr] == 1) {
				curr++;
			} else if (arr[curr] == 2) {
				swap(arr, curr, twoPos--);
			}
		}
	}

	public static void printArray(int arr[]) {
		for (int val : arr) {
			System.out.print(val + " ");
		}
		System.out.println();
	}

	public static void swap(int arr[], int i, int j) {
		int temp = arr[i];
		arr[i] = arr[j];
		arr[j] = temp;
	}
}
