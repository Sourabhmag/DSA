package graph_85_101;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

/**
 * @author smagdum
 * Problem - https://www.geeksforgeeks.org/problems/detect-cycle-in-a-directed-graph/1
 * Video - 89 
 */
public class GRF_089_CycleDetectionInDirectedGraphUsingDFS {
	private boolean dfs(Map<Integer, ArrayList<Integer>> graph, boolean isVisited[], boolean dfsVisited[], int src) {
		isVisited[src] = true;
		dfsVisited[src] = true;

		ArrayList<Integer> list = graph.getOrDefault(src, new ArrayList<Integer>());

		for (int val : list) {
			if (!isVisited[val]) {
				if (dfs(graph, isVisited, dfsVisited, val))
					return true;
			} else if (dfsVisited[val])
				return true;
		}
		dfsVisited[src] = false;
		return false;
	}

	public boolean isCyclic(int V, int[][] edges) {
		Map<Integer, ArrayList<Integer>> graph = new HashMap<>();
		for (int i = 0; i < edges.length; i++) {
			int u = edges[i][0];
			int v = edges[i][1];

			graph.computeIfAbsent(u, k -> new ArrayList<>()).add(v);
		}

		boolean isVisited[] = new boolean[V];
		boolean dfsVisited[] = new boolean[V];

		for (int i = 0; i < V; i++) {
			if (!isVisited[i]) {
				if (dfs(graph, isVisited, dfsVisited, i)) {
					return true;
				}
			}
		}
		return false;
	}
}
