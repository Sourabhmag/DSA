package graph_85_101;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Stack;

/**
 * @author smagdum
 * Problem - https://www.naukri.com/code360/problems/topological-sort_982938?topList=love-babbar-dsa-sheet-problems&leftPanelTab=0&utm_source=youtube&utm_medium=affiliate&utm_campaign=Lovebabbar&leftPanelTabValue=PROBLEM
 * Video 90
 */
public class GRF_090_TopologicalSortUsingDFS {
	private static void dfs(Map<Integer, ArrayList<Integer>> adjList, Stack<Integer> stack, boolean isVisited[],
			int src) {
		isVisited[src] = true;
		ArrayList<Integer> list = adjList.getOrDefault(src, new ArrayList<>());

		for (int vertex : list) {
			if (!isVisited[vertex]) {
				dfs(adjList, stack, isVisited, vertex);
			}
		}
		stack.push(src);
	}

	public static ArrayList<Integer> topologicalSort(ArrayList<ArrayList<Integer>> edges, int v, int e) {
		Map<Integer, ArrayList<Integer>> adjList = new HashMap<>();

		for (int i = 0; i < e; i++) {
			int u = edges.get(i).get(0);
			int s = edges.get(i).get(1);

			adjList.computeIfAbsent(u, k -> new ArrayList<>()).add(s);
		}

		boolean isVisited[] = new boolean[v];
		Stack<Integer> stack = new Stack<>();

		for (int i = 0; i < v; i++) {
			if (!isVisited[i]) {
				dfs(adjList, stack, isVisited, i);
			}
		}

		ArrayList<Integer> res = new ArrayList<>();
		while (!stack.isEmpty()) {
			res.add(stack.pop());
		}
		return res;
	}
}
