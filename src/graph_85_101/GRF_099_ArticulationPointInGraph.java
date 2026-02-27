package graph_85_101;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.function.BiConsumer;

/**
 * @author smagdum
 * Video 99
 */
public class GRF_099_ArticulationPointInGraph {
	public static void main(String[] args) {
		GRF_099_ArticulationPointInGraph ag = new GRF_099_ArticulationPointInGraph();
		ArrayList<ArrayList<Integer>> edges = new ArrayList<>();
		BiConsumer<Integer, Integer> addEdge = (u, v) -> {
		    edges.add(new ArrayList<>(Arrays.asList(u, v)));
		};

		// Add edges
		addEdge.accept(0, 3);
		addEdge.accept(3, 4);
		addEdge.accept(0, 4);
		addEdge.accept(0, 1);
		addEdge.accept(1, 2);
		
		System.out.println(ag.getArticulationPoints(edges, 5));
	}

	private ArrayList<Integer> getArticulationPoints(ArrayList<ArrayList<Integer>> edges, int v) {
		ArrayList<Integer> res = new ArrayList<Integer>();
		Map<Integer, ArrayList<Integer>> adjList = new HashMap<Integer, ArrayList<Integer>>();

		for (ArrayList<Integer> list : edges) {
			int u = list.get(0);
			int w = list.get(1);

			adjList.computeIfAbsent(u, k -> new ArrayList<>()).add(w);
			adjList.computeIfAbsent(w, k -> new ArrayList<>()).add(u);
		}

		int low[] = new int[v];
		int disc[] = new int[v];
		int timer[] = new int[1];

		Arrays.fill(low, -1);
		Arrays.fill(disc, -1);
		boolean visited[] = new boolean[v];

		for (int node = 0; node < v; node++) {
			if (!visited[node]) {
				dfs(node, -1, low, disc, timer, adjList, visited, res);
			}
		}
		return res;
	}

	private void dfs(int node, int parent, int[] low, int[] disc, int[] timer, Map<Integer, ArrayList<Integer>> adjList,
			boolean[] visited, ArrayList<Integer> res) {
		visited[node] = true;
		low[node] = timer[0];
		disc[node] = timer[0];
		timer[0]++;

		ArrayList<Integer> list = adjList.getOrDefault(node, new ArrayList<Integer>());

		for (int nbr : list) {
			if (nbr == parent) {
				continue;
			} else if (!visited[nbr]) {
				dfs(nbr, node, low, disc, timer, adjList, visited, res);
				low[node] = Math.min(low[node], low[nbr]);

				if (low[nbr] >= disc[node] && parent != -1) {
					res.add(node);
				}
			} else {
				low[node] = Math.min(low[node], low[nbr]);
			}
		}
		if(list.size() > 1 && parent == -1) {
			res.add(node);
		}
	}
}
