package graph_85_101;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.PriorityQueue;

/**
 * @author smagdum
 * Problem - https://www.naukri.com/code360/problems/dijkstra-s-shortest-path_920469?leftPanelTab=0&utm_source=youtube&utm_medium=affiliate&utm_campaign=Lovebabbar&leftPanelTabValue=PROBLEM
 * Video 95
 */
public class GRF_095_ShortestPathUsingDijkstrasAlgo {
	static class Pair {
		int vertex;
		int weight;

		public Pair(int vertex, int weight) {
			this.vertex = vertex;
			this.weight = weight;
		}
	}

	public static ArrayList<Integer> dijkstra(ArrayList<ArrayList<Integer>> vec, int vertices, int edges, int source) {
		Map<Integer, ArrayList<Pair>> adjList = new HashMap<>();

		for (ArrayList<Integer> edge : vec) {
			int u = edge.get(0);
			int v = edge.get(1);
			int w = edge.get(2);
			adjList.computeIfAbsent(u, k -> new ArrayList<Pair>()).add(new Pair(v, w));
			adjList.computeIfAbsent(v, k -> new ArrayList<Pair>()).add(new Pair(u, w));
		}

		PriorityQueue<Pair> minHeap = new PriorityQueue<>(((p1, p2) -> Integer.compare(p1.weight, p2.weight)));

		int distArr[] = new int[vertices];
		Arrays.fill(distArr, Integer.MAX_VALUE);
		distArr[source] = 0;
		minHeap.offer(new Pair(source, 0));

		while (!minHeap.isEmpty()) {
			Pair pair = minHeap.poll();
			ArrayList<Pair> list = adjList.getOrDefault(pair.vertex, new ArrayList<>());

			for (Pair p : list) {
				if (distArr[pair.vertex] != Integer.MAX_VALUE) {
					int distance = distArr[pair.vertex] + p.weight;
					if (distance < distArr[p.vertex]) {
						distArr[p.vertex] = distance;
						minHeap.offer(new Pair(p.vertex, distance));
					}
				}

			}
		}

		ArrayList<Integer> res = new ArrayList<>();
		for (int val : distArr) {
			res.add(val);
		}
		return res;
	}
}
