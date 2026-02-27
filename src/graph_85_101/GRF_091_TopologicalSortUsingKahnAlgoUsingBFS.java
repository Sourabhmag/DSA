package graph_85_101;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.Map;
import java.util.Queue;

/**
 * @author smagdum
 * Problem - https://www.naukri.com/code360/problems/topological-sort_982938?topList=love-babbar-dsa-sheet-problems&leftPanelTab=0&utm_source=youtube&utm_medium=affiliate&utm_campaign=Lovebabbar&leftPanelTabValue=PROBLEM
 * Video 91 
 */
public class GRF_091_TopologicalSortUsingKahnAlgoUsingBFS {
	public static ArrayList<Integer> topologicalSort(ArrayList<ArrayList<Integer>> edges, int v, int e) {
		Map<Integer, ArrayList<Integer>> adjList = new HashMap<>();

		for (int i = 0; i < e; i++) {
			int u = edges.get(i).get(0);
			int s = edges.get(i).get(1);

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

		ArrayList<Integer> res = new ArrayList<>();
		while (!queue.isEmpty()) {
			int vertex = queue.poll();
			res.add(vertex);
			ArrayList<Integer> list = adjList.getOrDefault(vertex, new ArrayList<>());
			for (int val : list) {
				inDegree[val]--;
				if (inDegree[val] == 0) {
					isVisited[val] = true;
					queue.offer(val);
				}
			}
		}
		return res;
	}
}
