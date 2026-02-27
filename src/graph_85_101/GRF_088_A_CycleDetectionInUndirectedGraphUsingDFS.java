package graph_85_101;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

/**
 * @author smagdum
 * Problem - https://www.geeksforgeeks.org/problems/detect-cycle-in-an-undirected-graph/1
 * Video - 88
 */
public class GRF_088_A_CycleDetectionInUndirectedGraphUsingDFS {
	private boolean dfs(Map<Integer, ArrayList<Integer>> graph, boolean isVisited[], int parent, int src) {
		isVisited[src] = true;
		ArrayList<Integer> list = graph.getOrDefault(src, new ArrayList<>());

		for (int val : list) {
			if (!isVisited[val]) {
				boolean res = dfs(graph, isVisited, src, val);
				if (res)
					return true;
			} else if (val != parent) {
				return true;
			}
		}
		return false;
	}

	public boolean isCycle(int V, int[][] edges) {
		Map<Integer, ArrayList<Integer>> graph = new HashMap<>();
		for (int[] edge : edges) {
			int u = edge[0], v = edge[1];
			graph.computeIfAbsent(u, k -> new ArrayList<>()).add(v);
			graph.computeIfAbsent(v, k -> new ArrayList<>()).add(u);
		}

		boolean[] isVisited = new boolean[V];

		for (int i = 0; i < V; i++) {
			if (!isVisited[i]) {
				if (dfs(graph, isVisited, -1, i)) {
					return true;
				}
			}
		}
		return false;
	}
}
