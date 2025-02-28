package stack;

/**
 * @author smagdum
 * Problem - https://www.naukri.com/code360/problems/n-stacks-in-an-array_1164271?topList=love-babbar-dsa-sheet-problems&leftPanelTab=0%3Fsource%3Dyoutube&campaign=Lovebabbarcodestudio11thfeb&utm_source=youtube&utm_medium=affiliate&utm_campaign=Lovebabbarcodestudio11thfeb
 * Video 58
 */
public class NStacksInAnArray {
	int arr[];
	int top[];
	int next[];
	int s;
	int n;
	int freeSpot;

	/**
	 * 
	 * @param N - Number of stacks
	 * @param S - size of array
	 */
	public NStacksInAnArray(int N, int S) {
		arr = new int[S];
		top = new int[N];

		for (int i = 0; i < N; i++) {
			top[i] = -1;
		}
		next = new int[S];
		for (int i = 0; i < S; i++) {
			next[i] = i + 1;
		}

		next[S - 1] = -1;
		s = S;
		n = N;
		freeSpot = 0;
	}

	// Pushes 'X' into the Mth stack. Returns true if it gets pushed into the stack,
	// and false otherwise.
	public boolean push(int x, int m) {
		if (freeSpot == -1) {
			return false;
		}
		int index = freeSpot;
		freeSpot = next[index];
		arr[index] = x;
		next[index] = top[m - 1];
		top[m - 1] = index;
		return true;
	}

	// Pops top element from Mth Stack. Returns -1 if the stack is empty, otherwise
	// returns the popped element.
	public int pop(int m) {
		if (top[m - 1] == -1) {
			return -1;
		}
		int index = top[m - 1];
		top[m - 1] = next[index];
		next[index] = freeSpot;
		freeSpot = index;
		return arr[index];
	}
}
