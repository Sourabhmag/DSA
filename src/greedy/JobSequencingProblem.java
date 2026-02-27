package greedy;

import java.util.ArrayList;
import java.util.Arrays;

/**
 * @author smagdum
 * Problem - https://www.geeksforgeeks.org/problems/job-sequencing-problem-1587115620/1
 */
public class JobSequencingProblem {
	public ArrayList<Integer> jobSequencing(int[] deadline, int[] profit) {
		// code here
		int n = deadline.length;
		int job[][] = new int[n][2];
		int maxDeadLine = Integer.MIN_VALUE;

		for (int i = 0; i < n; i++) {
			job[i][0] = deadline[i];
			job[i][1] = profit[i];
			maxDeadLine = Math.max(maxDeadLine, deadline[i]);
		}

		Arrays.sort(job, (a, b) -> Integer.compare(b[1], a[1]));
		boolean isAva[] = new boolean[maxDeadLine + 1];
		
		int total = 0;
		int totalProfit = 0;

		for (int i = 0; i < n; i++) {
			int deadL = job[i][0];
			for (int j = deadL; j > 0; j--) {
				if (!isAva[j]) {
					total++;
					isAva[j] = true;
					totalProfit += job[i][1];
					break;
				}
			}
		}

		ArrayList<Integer> list = new ArrayList<>();
		list.add(total);
		list.add(totalProfit);
		return list;
	}
}
