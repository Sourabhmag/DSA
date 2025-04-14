package heap;

/**
 * @author smagdum
 * Problem - https://www.geeksforgeeks.org/problems/merge-two-binary-max-heap0144/1
 * Video 75
 */
public class MergeTwoBinaryMaxHeaps {
	public void swap(int res[], int i, int j) {
		int temp = res[i];
		res[i] = res[j];
		res[j] = temp;
	}

	public void buildHeap(int res[], int index) {
		int rootIndex = (index - 1) / 2;
		if (res[rootIndex] < res[index]) {
			swap(res, rootIndex, index);
			index = rootIndex;
			buildHeap(res, index);
		}
	}

	public int[] mergeHeaps(int[] a, int[] b, int n, int m) {
		int res[] = new int[n + m];
		int i = 0;
		int j = 0;
		res[i++] = a[0];
		int index = 0;
		while (i < n && j < m) {
			index++;
			if (a[i] > b[j]) {
				res[index] = a[i];
				buildHeap(res, index);
				i++;
			} else {
				res[index] = b[j];
				buildHeap(res, index);
				j++;
			}
		}

		while (i < n) {
			index++;
			res[index] = a[i];
			buildHeap(res, index);
			i++;
		}

		while (j < m) {
			index++;
			res[index] = b[j];
			buildHeap(res, index);
			j++;
		}
		return res;
	}
}
