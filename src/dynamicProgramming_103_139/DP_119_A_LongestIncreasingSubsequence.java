package dynamicProgramming_103_139;

import java.util.ArrayList;

/**
 * @author smagdum
 * Problem - https://www.geeksforgeeks.org/problems/longest-increasing-subsequence-1587115620/1
 * Video 119
 */
public class DP_119_A_LongestIncreasingSubsequence {
	/*
	 * Approach 1 - Memoization
	 * TC - O(n2)
	 * SC - O(n2)
	 */
	static int memoization(int arr[], int i, int j, int dp[][]) {
		if (i >= arr.length) {
			return 0;
		}

		if (dp[i][j + 1] != -1)
			return dp[i][j + 1];

		int incl = 0;
		if (j == -1 || arr[i] > arr[j]) {
			incl = 1 + memoization(arr, i + 1, i, dp);
		}

		int excl = memoization(arr, i + 1, j, dp);

		dp[i][j + 1] = Math.max(incl, excl);
		return dp[i][j + 1];
	}

	/*
	 * Approach 2 - Tabulation
	 * TC - O(n2)
	 * SC - O(n2)
	 */
	static int tabulation(int arr[]) {
		int n = arr.length;
		int dp[][] = new int[n + 1][n + 1];

		for (int i = n - 1; i >= 0; i--) {
			for (int j = i - 1; j >= -1; j--) {
				int incl = 0;
				if (j == -1 || arr[i] > arr[j]) {
					incl = 1 + dp[i + 1][i + 1];
				}

				int excl = dp[i + 1][j + 1];

				dp[i][j + 1] = Math.max(incl, excl);
			}
		}
		return dp[0][0];
	}

	/*
	 * Approach 3 - Space Optimized
	 * TC - O(n2)
	 * SC - O(n)
	 */
	static int spaceOptimized(int arr[]) {
		int n = arr.length;
		int curr[] = new int[n + 1];
		int next[] = new int[n + 1];

		// int dp[][] = new int[n+1][n+1];
		// for(int i=0; i<n; i++){
		// dp[i] = new int[n+1];
		// Arrays.fill(dp[i], -1);
		// }
		// return getLongestSS(arr, 0, -1, dp);

		for (int i = n - 1; i >= 0; i--) {
			for (int j = i - 1; j >= -1; j--) {
				int incl = 0;
				if (j == -1 || arr[i] > arr[j]) {
					incl = 1 + next[i + 1];
				}

				int excl = next[j + 1];

				curr[j + 1] = Math.max(incl, excl);
			}
			next = curr;
			curr = new int[n + 1];
		}
		return next[0];

	}
	
	
	/*
	 * Approach 4 - Binary Search
	 * TC - O(nlogn)
	 * SC - O(n)
	 */
	static int binarySearch(ArrayList<Integer> list, int target){
        int s = 0;
        int e = list.size() - 1;
        int ans = e; // Safe fallback
        while (s <= e) {
            int mid = s + (e - s) / 2;
            if (list.get(mid) >= target) {
                ans = mid;
                e = mid - 1;
            } else {
                s = mid + 1;
            }
        }
        return ans;
    }
    static int lis(int arr[]) {
        ArrayList<Integer> list = new ArrayList<>();
        int n = arr.length;
        
        for(int i=0; i<n; i++){
            if(list.isEmpty() || list.get(list.size()-1) < arr[i]){
                list.add(arr[i]);
            }else{
                int index = binarySearch(list, arr[i]);
                list.set(index, arr[i]);
            }
        }
        // System.out.println(list);
        return list.size();
    }
}
