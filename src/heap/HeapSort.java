package heap;

/**
 * @author smagdum
 * Video 74
 */
public class HeapSort {
	
	public static void swap(int arr[], int i, int j) {
		int temp = arr[i];
		arr[i] = arr[j];
		arr[j] = temp;
	}
	
	public static void heapify(int arr[], int n, int i) {
		int largest = i;
		int left = 2*i+1;
		int right = 2*i+2;
		
		if(left < n && arr[left] > arr[largest]) {
			largest = left;
		}
		
		if(right < n && arr[right] > arr[largest]) {
			largest = right;
		}
		
		if(largest != i) {
			swap(arr, i, largest);
			heapify(arr, n, largest);
		}
	}
	public static void print(int arr[]) {
		for(int val : arr) {
			System.out.print(val+" ");
		}
		System.out.println();
	}
	public static void main(String[] args) {
		int[] arr = {10,9,8,7,6,5,4,3,2,1,0};
		
		int n = arr.length;
		int end = n-1;
		while(end > 0) {
			swap(arr, end,0);
			end--;
			heapify(arr, end, 0);
		}
		print(arr);
	}
}
