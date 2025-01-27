package bitManipulation;

/**
 * @author smagdum
 * Problem - https://leetcode.com/problems/power-of-two/
 * Sample - 
 * 			Input: n = 1
 *			Output: true
 *			Explanation: 20 = 1
 * Constrains - [-231 <= n <= 231 - 1]
 */
public class PowerOfTwo {
	public boolean isPowerOfTwo(int n) {
        int val = 1;
        for(int i=0;i<=30;i++){
            if(val == n)
                return true;
            val*=2;
        }
        return false;
    }
}
