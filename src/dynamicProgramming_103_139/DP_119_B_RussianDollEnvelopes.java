package dynamicProgramming_103_139;

import java.util.ArrayList;
import java.util.Arrays;

/**
 * @author smagdum
 * Problem - https://leetcode.com/problems/russian-doll-envelopes/
 * Video 119
 */
public class DP_119_B_RussianDollEnvelopes {
	private int binarySearch(ArrayList<Integer> list, int target) {
		int s = 0;
		int e = list.size() - 1;
		int ans = 0;

		while (s <= e) {
			int mid = s + (e - s) / 2;
			if (list.get(mid) == target) {
				return mid;
			} else if (list.get(mid) < target) {
				s = mid + 1;
			} else {
				ans = mid;
				e = mid - 1;
			}
		}
		return ans;
	}

	public int maxEnvelopes(int[][] env) {
		int n = env.length;
		ArrayList<Integer> list = new ArrayList<>();
		Arrays.sort(env, ((e1, e2) -> {
			if (e1[0] == e2[0]) {
				return Integer.compare(e2[1], e1[1]);
			}
			return Integer.compare(e1[0], e2[0]);
		}));
		list.add(env[0][1]);
		for (int i = 1; i < n; i++) {
			int size = list.size();
			int val = list.get(size - 1);

			if (val < env[i][1]) {
				list.add(env[i][1]);
			} else {
				int index = binarySearch(list, env[i][1]);
				list.set(index, env[i][1]);
			}
		}
		return list.size();
	}
}
