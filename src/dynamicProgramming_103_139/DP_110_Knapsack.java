package dynamicProgramming_103_139;

/**
 * @author smagdum
 * Problem - https://www.naukri.com/code360/problems/0-1-knapsack_920542?topList=love-babbar-dsa-sheet-problems&leftPanelTab=0&utm_source=youtube&utm_medium=affiliate&utm_campaign=Lovebabbar&leftPanelTabValue=PROBLEM
 * Video - 110
 */
public class DP_110_Knapsack {
	
	/*
	 * Approach 1 = Memoization
	 * TC - O(n*w)
	 * SC - O(n*w)
	 */
	private static int getProfitWithMemoization(int[] weight, int[] value, int i, int maxWeight, int dp[][]){
        if(i == 0){
            if(weight[i] <= maxWeight){
                return value[i];
            }else{
                return 0;
            }
        }

        if(dp[maxWeight][i] != -1) return dp[maxWeight][i];
        int take = 0;
        
        if(maxWeight - weight[i] >= 0){
            take = value[i] + getProfitWithMemoization(weight, value, i-1, maxWeight - weight[i], dp);
        }

        int skip = getProfitWithMemoization(weight, value, i-1, maxWeight, dp);
        dp[maxWeight][i] = Math.max(take, skip);
        return dp[maxWeight][i];

    }
	
	/*
	 * Approach 2 = Tabulation
	 * TC - O(n*w)
	 * SC - O(n*w)
	 */
	private static int getProfitWithTabulation(int[] weight, int[] value, int n, int maxWeight){
		int dp[][] = new int[n][maxWeight+1];
		
		for(int w = weight[0]; w <= maxWeight; w++) {
			dp[0][w] = value[w];
		}
		
		for(int i=1; i<n; i++){
            for(int j=maxWeight; j >= 0; j--){
                int take = 0;
                if(j - weight[i] >= 0){
                    take = value[i] + dp[i-1][j - weight[i]];
                }
                int skip = dp[i-1][j];

                dp[i][j] = Math.max(take, skip);
            }
        }

		return dp[n][maxWeight];
	}
	    
	/*
	 * Approach 3 - space optimization
	 * TC - O(n*w)
	 * SC - O(w)
	 */
    static int knapsack(int[] weight, int[] value, int n, int maxWeight) {
        // int dp[][] = new int[n][maxWeight+1];
        // for(int i=0; i<=maxWeight; i++){
        //     dp[i] = new int[n];
        //     Arrays.fill(dp[i], -1);
        // }
        // return getProfit(weight, value, n-1, maxWeight, dp);
        // int curr[] = new int[maxWeight+1];
        int prev[] = new int[maxWeight+1];

        for(int i=weight[0]; i<=maxWeight; i++){
            if(i <= maxWeight){
                prev[i] = value[0];
            }else{
                prev[i] = 0;
            }
        }

        for(int i=1; i<n; i++){
            for(int j=maxWeight; j >= 0; j--){
                int take = 0;
                if(j - weight[i] >= 0){
                    take = value[i] + prev[j - weight[i]];
                }
                int skip = prev[j];

                prev[j] = Math.max(take, skip);
            }
        }
        return prev[maxWeight];
    }
}
