package graph_85_101;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.Map;
import java.util.Queue;

/**
 * @author smagdum
 * Problem - https://leetcode.com/problems/number-of-islands/
 * Note - Find Optimized Approach
 */
public class NumberOfIslands {
	private void bfs(Map<Integer, ArrayList<Integer>> graph, boolean isVisited[], int j) {
		Queue<Integer> queue = new LinkedList<>();
		queue.offer(j);
		isVisited[j] = true;

		while (!queue.isEmpty()) {
			int size = queue.size();
			for (int i = 0; i < size; i++) {
				int val = queue.poll();
				ArrayList<Integer> list = graph.get(val);
				for (int ver : list) {
					if (!isVisited[ver]) {
						queue.offer(ver);
						isVisited[ver] = true;
					}
				}
			}
		}
	}

	public int numIslands(char[][] grid) {
		Map<Integer, ArrayList<Integer>> graph = new HashMap<>();
		int m = grid.length;
		int n = grid[0].length;
		int dir[][] = new int[][] { new int[] { 1, 0 }, new int[] { -1, 0 }, new int[] { 0, 1 }, new int[] { 0, -1 } };
		for (int i = 0; i < m; i++) {
			for (int j = 0; j < n; j++) {
				if (grid[i][j] == '1') {
					int num = i * n + j;
					ArrayList<Integer> list = new ArrayList<>();
					for (int dirArr[] : dir) {
						int p = i + dirArr[0];
						int q = j + dirArr[1];
						if (p >= 0 && p < m && q >= 0 && q < n && grid[p][q] == '1') {
							list.add(p * n + q);
						}
					}
					graph.put(num, list);
				}
			}
		}
		// System.out.println(graph);
		int size = m * n;
		boolean isVisited[] = new boolean[size];
		int res = 0;
		for (int i = 0; i < size; i++) {
			int p = i / n;
			int q = i - p * n;
			if (!isVisited[i] && grid[p][q] == '1') {
				res++;
				bfs(graph, isVisited, i);
			}
		}
		return res;
	}
}
