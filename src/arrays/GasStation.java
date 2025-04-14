package arrays;

/**
 * @author smagdum
 * Problem - https://leetcode.com/problems/gas-station/
 */
public class GasStation {
	public int canCompleteCircuit(int[] gas, int[] cost) {
		int n = gas.length;
		int totalSum = 0;
		int tank = 0;
		int potentialStart = 0;
		for (int i = 0; i < n; i++) {
			int diff = gas[i] - cost[i];
			totalSum += diff;
			tank += diff;
			if (tank < 0) {
				potentialStart = i + 1;
				tank = 0;
			}
		}
		return (totalSum >= 0) ? potentialStart : -1;
	}
}
