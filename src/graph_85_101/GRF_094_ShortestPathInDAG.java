package graph_85_101;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.Stack;

/**
 * @author smagdum
 * Video 94
 */
public class GRF_094_ShortestPathInDAG {
	static class Pair {
		int vertex;
		int weight;

		public Pair(int vertex, int weight) {
			this.vertex = vertex;
			this.weight = weight;
		}

		@Override
		public String toString() {
			return "[" + vertex + ", " + weight + "]";
		}
	}

	public static void main(String[] args) {
		Map<Integer, ArrayList<Pair>> adjList = new HashMap<>();
		addEdge(adjList, 0, 1, 5);
		addEdge(adjList, 0, 2, 3);
		addEdge(adjList, 1, 2, 2);
		addEdge(adjList, 1, 3, 6);
		addEdge(adjList, 2, 3, 7);
		addEdge(adjList, 2, 4, 4);
		addEdge(adjList, 2, 5, 2);
		addEdge(adjList, 3, 4, -1);
		addEdge(adjList, 4, 5, -2);
		int[] res = shortestPath(6, 1, adjList);
		print(res);
	}

	private static void print(int[] res) {
		for (int val : res) {
			System.out.print(val + " ");
		}
	}

	private static void addEdge(Map<Integer, ArrayList<Pair>> adjList, int u, int v, int weight) {
		adjList.computeIfAbsent(u, k -> new ArrayList<Pair>()).add(new Pair(v, weight));
	}

	public static void dfs(Map<Integer, ArrayList<Pair>> adjList, boolean isVisited[], Stack<Integer> topSort,
			int src) {
		isVisited[src] = true;
		ArrayList<Pair> list = adjList.getOrDefault(topSort, new ArrayList<GRF_094_ShortestPathInDAG.Pair>());

		for (Pair pair : list) {
			if (!isVisited[pair.vertex]) {
				dfs(adjList, isVisited, topSort, pair.vertex);
			}
		}
		topSort.add(src);
	}

	public static int[] shortestPath(int v, int src, Map<Integer, ArrayList<Pair>> adjList) {

		boolean isVisited[] = new boolean[v];
		Stack<Integer> topSort = new Stack<Integer>();

		for (int i = 0; i < v; i++) {
			if (!isVisited[i]) {
				dfs(adjList, isVisited, topSort, i);
			}
		}

		Collections.reverse(topSort);

		int disArr[] = new int[v];
		Arrays.fill(disArr, Integer.MAX_VALUE);
		disArr[src] = 0;

		while (!topSort.isEmpty()) {
			int vertex = topSort.pop();
			if (disArr[vertex] != Integer.MAX_VALUE) {
				ArrayList<Pair> list = adjList.getOrDefault(vertex, new ArrayList<>());
				for (Pair pair : list) {
					int distance = disArr[vertex] + pair.weight;
					if (distance < disArr[pair.vertex]) {
						disArr[pair.vertex] = distance;
					}
				}
			}
		}

		return disArr;
	}
}
