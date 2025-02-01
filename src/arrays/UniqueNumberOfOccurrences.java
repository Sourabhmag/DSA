package arrays;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;


/**
 * @author smagdum
 * Problem - https://leetcode.com/problems/unique-number-of-occurrences/
 * Input: arr = [1,2,2,1,1,3]
 * Output: true
 * Explanation: The value 1 has 3 occurrences, 2 has 2 and 3 has 1. No two values have the same number of occurrences.
 */
public class UniqueNumberOfOccurrences {
	public boolean uniqueOccurrences(int[] arr) {
		Arrays.sort(arr);

		ArrayList<Integer> freq = new ArrayList<>();
		int count = 1;
		for (int i = 1; i < arr.length; i++) {
			if (arr[i - 1] == arr[i]) {
				count++;
			} else {
				freq.add(count);
				count = 1;
			}
		}

		freq.add(count);
		Collections.sort(freq);

		for (int i = 0; i < freq.size() - 1; i++) {

			if (freq.get(i).equals(freq.get(i + 1))) {
				return false;
			}
		}

		return true;
	}
}
