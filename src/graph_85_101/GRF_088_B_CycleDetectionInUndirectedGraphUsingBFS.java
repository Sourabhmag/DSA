package graph_85_101;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Queue;

/**
 * @author smagdum
 * Problem - https://www.geeksforgeeks.org/problems/detect-cycle-in-an-undirected-graph/1
 * Video - 88
 */
public class GRF_088_B_CycleDetectionInUndirectedGraphUsingBFS {
	private boolean bfs(Map<Integer, List<Integer>> graph, boolean[] isVisited, int start) {
		Queue<Integer> queue = new LinkedList<>();
		Map<Integer, Integer> parent = new HashMap<>();

		queue.offer(start);
		isVisited[start] = true;
		parent.put(start, -1);

		while (!queue.isEmpty()) {
			int current = queue.poll();
			for (int neighbor : graph.getOrDefault(current, Collections.emptyList())) {
				if (!isVisited[neighbor]) {
					isVisited[neighbor] = true;
					queue.offer(neighbor);
					parent.put(neighbor, current);
				} else if (parent.get(current) != neighbor) {
					// Cycle detected
					return true;
				}
			}
		}

		return false;
	}

	public boolean isCycle(int V, int[][] edges) {
		Map<Integer, List<Integer>> graph = new HashMap<>();
		for (int[] edge : edges) {
			int u = edge[0], v = edge[1];
			graph.computeIfAbsent(u, k -> new ArrayList<>()).add(v);
			graph.computeIfAbsent(v, k -> new ArrayList<>()).add(u);
		}

		boolean[] isVisited = new boolean[V];

		for (int i = 0; i < V; i++) {
			if (!isVisited[i]) {
				if (bfs(graph, isVisited, i)) {
					return true;
				}
			}
		}

		return false;
	}
}
