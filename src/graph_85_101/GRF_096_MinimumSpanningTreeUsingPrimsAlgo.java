package graph_85_101;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Map;
import java.util.PriorityQueue;

/**
 * @author smagdum
 * Problem - https://www.naukri.com/code360/problems/prim-s-mst_1095633?topList=love-babbar-dsa-sheet-problems&leftPanelTab=0&utm_source=youtube&utm_medium=affiliate&utm_campaign=Lovebabbar&leftPanelTabValue=PROBLEM
 * Video 96
 */
public class GRF_096_MinimumSpanningTreeUsingPrimsAlgo {
	static class Pair {
		int vertex;
		int weight;

		public Pair(int vertex, int weight) {
			this.vertex = vertex;
			this.weight = weight;
		}
	}

	public static ArrayList<ArrayList<Integer>> calculatePrimsMST(int n, int m, ArrayList<ArrayList<Integer>> g) {
		Map<Integer, ArrayList<Pair>> adjList = new HashMap<>();
		for (ArrayList<Integer> edge : g) {
			int u = edge.get(0), v = edge.get(1), w = edge.get(2);
			adjList.computeIfAbsent(u, k -> new ArrayList<>()).add(new Pair(v, w));
			adjList.computeIfAbsent(v, k -> new ArrayList<>()).add(new Pair(u, w));
		}

		boolean[] mst = new boolean[n + 1];
		int[] parent = new int[n + 1];
		int[] key = new int[n + 1];
		Arrays.fill(key, Integer.MAX_VALUE);
		Arrays.fill(parent, -1);

		PriorityQueue<Pair> minHeap = new PriorityQueue<>(Comparator.comparingInt(p -> p.weight));
		key[1] = 0;
		minHeap.offer(new Pair(1, 0));

		while (!minHeap.isEmpty()) {
			Pair current = minHeap.poll();
			int u = current.vertex;

			if (mst[u])
				continue;
			mst[u] = true;

			for (Pair neighbor : adjList.getOrDefault(u, new ArrayList<>())) {
				int v = neighbor.vertex;
				int w = neighbor.weight;

				if (!mst[v] && w < key[v]) {
					key[v] = w;
					parent[v] = u;
					minHeap.offer(new Pair(v, w));
				}
			}
		}

		ArrayList<ArrayList<Integer>> res = new ArrayList<>();
		for (int i = 2; i <= n; i++) {
			if (parent[i] != -1) {
				ArrayList<Integer> edge = new ArrayList<>();
				edge.add(parent[i]);
				edge.add(i);
				edge.add(key[i]);
				res.add(edge);
			}
		}

		return res;
	}
}
