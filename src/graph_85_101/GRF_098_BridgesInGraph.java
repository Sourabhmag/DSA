package graph_85_101;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * @author smagdum
 * Problem - https://www.naukri.com/code360/problems/bridges-in-graph_893026?leftPanelTab=0&utm_source=youtube&utm_medium=affiliate&utm_campaign=Lovebabbar&leftPanelTabValue=PROBLEM
 * Video 98
 */
public class GRF_098_BridgesInGraph {
	private static void dfs(int node, int par, int low[], int parent[], int disc[], boolean visited[],
			List<List<Integer>> res, Map<Integer, ArrayList<Integer>> adjList, int timer[]) {
		visited[node] = true;
		low[node] = timer[0];
		disc[node] = timer[0];
		timer[0]++;

		ArrayList<Integer> list = adjList.getOrDefault(node, new ArrayList<>());

		for (int nbr : list) {
			if (nbr == par) {
				continue;
			} else if (!visited[nbr]) {
				dfs(nbr, node, low, parent, disc, visited, res, adjList, timer);
				low[node] = Math.min(low[node], low[nbr]);
				if (low[nbr] > disc[node]) {
					List<Integer> ans = new ArrayList<>();
					ans.add(node);
					ans.add(nbr);
					res.add(ans);
				}
			} else {
				low[node] = Math.min(low[node], low[nbr]);
			}
		}
	}

	public static List<List<Integer>> findBridges(int[][] edges, int v, int e) {
		Map<Integer, ArrayList<Integer>> adjList = new HashMap<>();

		for (int edge[] : edges) {
			int u = edge[0];
			int w = edge[1];

			adjList.computeIfAbsent(u, k -> new ArrayList<>()).add(w);
			adjList.computeIfAbsent(w, k -> new ArrayList<>()).add(u);
		}

		List<List<Integer>> res = new ArrayList<>();
		boolean visited[] = new boolean[v];

		int low[] = new int[v];
		int parent[] = new int[v];
		int disc[] = new int[v];

		Arrays.fill(low, -1);
		Arrays.fill(disc, -1);
		Arrays.fill(parent, -1);
		int timer[] = new int[1];

		for (int i = 0; i < v; i++) {
			if (!visited[i]) {
				dfs(i, -1, low, parent, disc, visited, res, adjList, timer);
			}
		}
		return res;
	}
}
