package bitManipulation;

/**
 * @author smagdum
 * Problem - https://leetcode.com/problems/complement-of-base-10-integer/
 * Sample - 
 * 			Input: n = 5
 * 			Output: 2
 * 			Explanation: 5 is "101" in binary, with complement "010" in binary, which is 2 in base-10.
 * Constrains - [0 <= n < 109]
 */
public class ComplementOfBase_10_Integer {
	public int bitwiseComplement(int n) {
        int input = n;
        int mask = 0;
        if(n==0)
            return 1;
        while(n!=0){
            n=n>>1;
            mask=(mask<<1);
            mask = (mask|1);
        }
        
        return ((~input)&mask);
    }
}
