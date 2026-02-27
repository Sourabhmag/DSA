package graph_85_101;

import java.util.ArrayList;
import java.util.List;

/**
 * @author smagdum
 * Problem - https://www.naukri.com/code360/problems/dfs-traversal_630462?leftPanelTab=0&utm_source=youtube&utm_medium=affiliate&utm_campaign=Lovebabbar&leftPanelTabValue=PROBLEM
 * Video 87
 */
public class GRF_087_Dfs {
	public static ArrayList<ArrayList<Integer>> depthFirstSearch(int v, int e, ArrayList<ArrayList<Integer>> edges) {
		boolean[] visited = new boolean[v];
		List<List<Integer>> adjList = new ArrayList<>();

		for (int i = 0; i < v; i++) {
			adjList.add(new ArrayList<>());
		}

		for (ArrayList<Integer> edge : edges) {
			int u = edge.get(0);
			int w = edge.get(1);
			adjList.get(u).add(w);
			adjList.get(w).add(u);
		}

		ArrayList<ArrayList<Integer>> result = new ArrayList<>();

		for (int i = 0; i < v; i++) {
			if (!visited[i]) {
				ArrayList<Integer> component = new ArrayList<>();
				dfs(i, adjList, visited, component);
				result.add(component);
			}
		}

		return result;
	}

	private static void dfs(int node, List<List<Integer>> adjList, boolean[] visited, ArrayList<Integer> res) {
		visited[node] = true;
		res.add(node);
		for (int neighbor : adjList.get(node)) {
			if (!visited[neighbor]) {
				dfs(neighbor, adjList, visited, res);
			}
		}
	}
}
