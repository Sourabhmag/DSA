package graph_85_101;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Stack;

/**
 * @author smagdum
 * Problem - 
 * Video 100
 */
public class GRF_100_CountStronglyConnectedComponentsKosarajusAlgorithm {
	private static void dfs(int node, Stack<Integer> stack, boolean visited[],
			Map<Integer, ArrayList<Integer>> adjList) {
		visited[node] = true;
		ArrayList<Integer> list = adjList.getOrDefault(node, new ArrayList<>());

		for (int nbr : list) {
			if (!visited[nbr]) {
				dfs(nbr, stack, visited, adjList);
			}
		}
		stack.push(node);
	}

	public static int stronglyConnectedComponents(int v, ArrayList<ArrayList<Integer>> edges) {
		Map<Integer, ArrayList<Integer>> adjList = new HashMap<>();
		Map<Integer, ArrayList<Integer>> transposeAdjList = new HashMap<>();

		for (ArrayList<Integer> list : edges) {
			int u = list.get(0);
			int w = list.get(1);

			adjList.computeIfAbsent(u, k -> new ArrayList<>()).add(w);
			transposeAdjList.computeIfAbsent(w, k -> new ArrayList<>()).add(u);
		}

		Stack<Integer> stack = new Stack<>();
		boolean visited[] = new boolean[v];

		for (int node = 0; node < v; node++) {
			if (!visited[node]) {
				dfs(node, stack, visited, adjList);
			}
		}

		int count = 0;
		visited = new boolean[v];
		while (!stack.isEmpty()) {
			int node = stack.pop();
			if (!visited[node]) {
				count++;
				dfs(node, new Stack<>(), visited, transposeAdjList);
			}
		}
		return count;
	}
}
