package stack;

/**
 * @author smagdum
 * Problem - https://www.naukri.com/code360/problems/minimum-cost-to-make-string-valid_1115770?leftPanelTab=0%3Fsource%3Dyoutube&campaign=Lovebabbarcodestudio&utm_source=youtube&utm_medium=affiliate&utm_campaign=Lovebabbarcodestudio
 * Video 55
 */
public class MinimumCostToMakeStringValid {
	public static int findMinimumCost(String str) {
		int n = str.length();
		if (n % 2 == 1) {
			return -1;
		}
		int openCount = 0;
		int closeCount = 0;
		for (int i = 0; i < n; i++) {
			char ch = str.charAt(i);
			if (ch == '{') {
				openCount++;
			} else {
				if (openCount > 0) {
					openCount--;
				} else {
					closeCount++;
				}
			}
		}

		int ans = (openCount + 1) / 2 + (closeCount + 1) / 2;
		return ans;
	}
}
