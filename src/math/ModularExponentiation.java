package math;

/**
 * @author smagdum
 * Problem - https://www.naukri.com/code360/problems/modular-exponentiation_1082146?utm_source=youtube&utm_medium=affiliate&utm_campaign=love_babbar_7&leftPanelTabValue=PROBLEM
 * Sample Input 1 :
 * 2 
 * 3 1 2
 * 4 3 10
 * Sample Output 1 :
 * 1
 * 4
 * Video - 24
 */
public class ModularExponentiation {
	public static int modularExponentiation(int x, int n, int m) {
		int res = 1;
		while (n > 0) {
			if ((n & 1) == 1) {
				res = (int) (1L * res * x % m) % m;
			}

			x = (int) (1L * x % m * x % m) % m;
			n = n >> 1;
		}
		return (int) res;
	}
}
