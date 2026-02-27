package graph_85_101;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.Map;
import java.util.Queue;

/**
 * @author smagdum
 * Problem - https://www.naukri.com/code360/problems/shortest-path-in-an-unweighted-graph_981297?leftPanelTab=0&utm_source=youtube&utm_medium=affiliate&utm_campaign=Lovebabbar&leftPanelTabValue=PROBLEM
 * Video 93
 */
public class GRF_093_ShortestPathInUndirectedGraph {
	public static LinkedList<Integer> shortestPath(int[][] edges, int n, int m, int s, int t) {
		s = s - 1;
		t = t - 1;
		Map<Integer, ArrayList<Integer>> adjList = new HashMap<>();
		for (int i = 0; i < m; i++) {
			int u = edges[i][0] - 1;
			int v = edges[i][1] - 1;

			adjList.computeIfAbsent(u, k -> new ArrayList<>()).add(v);
			adjList.computeIfAbsent(v, k -> new ArrayList<>()).add(u);
		}

		Queue<Integer> queue = new LinkedList<>();
		LinkedList<Integer> res = new LinkedList<>();

		boolean isVisited[] = new boolean[n];
		int parent[] = new int[n];

		queue.offer(s);
		isVisited[s] = true;
		parent[s] = -1;

		while (!queue.isEmpty()) {
			int vertex = queue.poll();
			ArrayList<Integer> list = adjList.getOrDefault(vertex, new ArrayList<>());

			for (int val : list) {
				if (!isVisited[val]) {
					queue.offer(val);
					isVisited[val] = true;
					parent[val] = vertex;
				}
			}
		}

		ArrayList<Integer> resArr = new ArrayList<>();
		resArr.add(t + 1);
		while (t != s) {
			t = parent[t];
			resArr.add(t + 1);
		}

		for (int i = resArr.size() - 1; i >= 0; i--) {
			res.offer(resArr.get(i));
		}
		return res;
	}
}
