package bitManipulation;

/**
 * @author smagdum
 * problem  - https://leetcode.com/problems/number-of-1-bits/description/
 * Name - Number Of 1 Bits
 * Sample - 
 * 			Input: n = 128
 * 			Output: 1
 * 			Explanation: The input binary string 10000000 has a total of one set bit.
 */
public class NumberOf1Bits {

	public int hammingWeight(int n) {
        int result = 0;
        while(n!=0){
            if(n%2 == 1){
                result++;
            }
            n/=2;
        }
        return result;
    }
}
