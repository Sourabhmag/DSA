package arrays;

import java.util.Arrays;

/**
 * @author smagdum
 * Problem - https://leetcode.com/problems/k-diff-pairs-in-an-array/
 */
public class KDiffPairInArray {
	public int findPairs(int[] nums, int k) {
        Arrays.sort(nums);
        int i = 0;
        int n = nums.length;
        int j = 1;
        int count = 0;

        while(j < n){
            if(i == j || nums[j] - nums[i] < k){
                j++;
            }else if(nums[j] - nums[i] > k){
                i++;
            }else{
                count++;
                while(i+1 < n && nums[i] == nums[i+1]){
                    i++;
                }
                while(j+1 < n && nums[j] == nums[j+1]){
                    j++;
                }
                i++;
                j++;
            }
        }
        return count;
    }
}
