package arrays;

/**
 * @author smagdum
 * Problem - https://leetcode.com/problems/check-if-array-pairs-are-divisible-by-k/
 */
public class CheckIfArrayPairIsDivisibleByK {
	public boolean canArrange(int[] arr, int k) {
		int n = arr.length;
		int freq[] = new int[k];
		for (int i = 0; i < n; i++) {
			int index = (arr[i] % k + k) % k;
			freq[index]++;
		}
		if (freq[0] % 2 != 0) {
			return false;
		}

		int i = 1;

		while (i <= k - i) {
			if (freq[i] != freq[k - i]) {
				return false;
			}
			i++;
		}
		return true;
	}
}
