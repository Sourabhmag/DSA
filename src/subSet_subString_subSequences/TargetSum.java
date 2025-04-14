package subSet_subString_subSequences;

/**
 * @author smagdum
 * Problem - https://leetcode.com/problems/target-sum/
 */
public class TargetSum {
	int count = 0;
    public void getCount(int nums[], int target, int sum, int index, int n){
        if(index >= n){
            if(sum == target){
                count++;
            }
            return;
        }
    
        getCount(nums, target, sum + nums[index], index+1, n);
        getCount(nums, target, sum - nums[index], index+1, n);
    }
    public int findTargetSumWays(int[] nums, int target) {
        getCount(nums, target, 0, 0, nums.length);
        return count;
    }
}
