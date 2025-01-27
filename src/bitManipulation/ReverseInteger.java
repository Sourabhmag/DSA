package bitManipulation;

/**
 * @author smagdum
 * Problem - https://leetcode.com/problems/reverse-integer/
 * Sample - 
 * 			Input: x = 123
 * 			Output: 321
 * Constrain - [-231 <= x <= 231 - 1]
 */
public class ReverseInteger {
	public int reverse(int x) {
        int ans=0;
        while(x!=0){
            int ld=x%10;
            if(ans>Integer.MAX_VALUE/10 || ans<Integer.MIN_VALUE/10){
                return 0;
            }
            ans=ans*10+ld;
            x/=10;
        }
        return ans;
    }
}
