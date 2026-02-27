package graph_85_101;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.Map;
import java.util.Queue;

/**
 * @author smagdum
 * Problem - https://www.naukri.com/code360/problems/detect-cycle-in-a-directed-graph_1062626?leftPanelTab=0&utm_source=youtube&utm_medium=affiliate&utm_campaign=Lovebabbar&leftPanelTabValue=PROBLEM
 * Video 92
 */
public class GRF_092_CycleDetectInADirectedGraphUsingBFS {
	public static boolean detectCycleInDirectedGraph(int n, ArrayList<ArrayList<Integer>> edges) {
		Map<Integer, ArrayList<Integer>> adjList = new HashMap<>();
		int v = n;
		for (int i = 0; i < edges.size(); i++) {
			int u = edges.get(i).get(0) - 1;
			int s = edges.get(i).get(1) - 1;

			adjList.computeIfAbsent(u, k -> new ArrayList<>()).add(s);
		}

		int inDegree[] = new int[v];

		for (int i = 0; i < v; i++) {
			ArrayList<Integer> list = adjList.getOrDefault(i, new ArrayList<>());
			for (int val : list) {
				inDegree[val]++;
			}
		}

		boolean isVisited[] = new boolean[v];
		Queue<Integer> queue = new LinkedList<>();
		for (int i = 0; i < v; i++) {
			if (inDegree[i] == 0) {
				isVisited[i] = true;
				queue.offer(i);
			}
		}

		int cnt = 0;
		while (!queue.isEmpty()) {
			int vertex = queue.poll();
			cnt++;
			ArrayList<Integer> list = adjList.getOrDefault(vertex, new ArrayList<>());
			for (int val : list) {
				inDegree[val]--;
				if (inDegree[val] == 0) {
					isVisited[val] = true;
					queue.offer(val);
				}
			}
		}
		return cnt == v ? false : true;
	}
}
