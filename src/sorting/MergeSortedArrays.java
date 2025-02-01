package sorting;

/**
 * @author smagdum 
 * Problem -
 *         https://leetcode.com/problems/merge-sorted-array/description/
 * Video 20
 */
public class MergeSortedArrays {
	public void merge(int[] nums1, int m, int[] nums2, int n) {

		if (m == 0) {
			nums1[0] = nums2[0];
		}
		int i = m + n - 1;
		m--;
		n--;

		while (i >= 0) {
			if (m >= 0 && n >= 0) {
				if (nums1[m] > nums2[n]) {
					nums1[i] = nums1[m];
					m--;
				} else {
					nums1[i] = nums2[n];
					n--;
				}
			} else if (m >= 0) {
				nums1[i] = nums1[m];
				m--;
			} else if (n >= 0) {
				nums1[i] = nums2[n];
				n--;
			}
			i--;
		}
	}
}
