package graph_85_101;

import java.util.LinkedList;
import java.util.Queue;

/**
 * @author smagdum
 * Problem - https://leetcode.com/problems/rotting-oranges/
 */
public class RottingOranges {
	class Pair {
		int i;
		int j;

		public Pair(int i, int j) {
			this.i = i;
			this.j = j;
		}
	}

	public int orangesRotting(int[][] grid) {
		int m = grid.length;
		int n = grid[0].length;
		int good = 0;

		Queue<Pair> queue = new LinkedList<>();
		for (int i = 0; i < m; i++) {
			for (int j = 0; j < n; j++) {
				if (grid[i][j] == 2) {
					queue.offer(new Pair(i, j));
				} else if (grid[i][j] == 1) {
					good++;
				}
			}
		}

		int ans = 0;
		int dir[][] = new int[][] { new int[] { 1, 0 }, new int[] { -1, 0 }, new int[] { 0, 1 }, new int[] { 0, -1 } };
		while (!queue.isEmpty() && good > 0) {
			int size = queue.size();
			for (int i = 0; i < size; i++) {
				Pair pair = queue.poll();
				for (int[] dirArr : dir) {
					int p = pair.i + dirArr[0];
					int q = pair.j + dirArr[1];
					if (p >= 0 && p < m && q >= 0 && q < n && grid[p][q] == 1) {
						grid[p][q] = 2;
						queue.offer(new Pair(p, q));
						good--;
					}
				}
			}
			ans++;
		}
		return good == 0 ? ans : -1;
	}
}
