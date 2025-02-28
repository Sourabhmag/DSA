package queue;

/**
 * @author smagdum
 * Problem - https://www.naukri.com/code360/problems/n-queue-using-array_1170053?leftPanelTabValue=PROBLEM
 * Video 61
 */
public class NQueueUsingArray {
	int arr[];
	int next[];
	int front[];
	int rear[];
	int size;
	int qn;
	int freeSpot;

	public NQueueUsingArray(int n, int s) {
		arr = new int[s];
		next = new int[s];
		for (int i = 0; i < s; i++) {
			next[i] = i + 1;
		}

		next[s - 1] = -1;

		front = new int[n];
		rear = new int[n];

		for (int i = 0; i < n; i++) {
			front[i] = -1;
			rear[i] = -1;
		}

		size = s;
		qn = n;
		freeSpot = 0;
	}

	// Enqueues 'X' into the Mth queue. Returns true if it gets pushed into the
	// queue, and false otherwise.
	public boolean enqueue(int x, int m) {
		if (freeSpot == -1) {
			return false;
		}

		int index = freeSpot;
		freeSpot = next[index];
		if (front[m - 1] == -1) {
			front[m - 1] = index;
		} else {
			next[rear[m - 1]] = index;
		}

		next[index] = -1;
		rear[m - 1] = index;
		arr[index] = x;
		return true;
	}

	// Dequeues top element from Mth queue. Returns -1 if the queue is empty,
	// otherwise returns the popped element.
	public int dequeue(int m) {
		if (front[m - 1] == -1) {
			return -1;
		}

		int index = front[m - 1];
		front[m - 1] = next[index];
		next[index] = freeSpot;
		freeSpot = index;
		return arr[index];
	}
}
