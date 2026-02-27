package graph_85_101;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

/**
 * @author smagdum
 * Problem - https://www.naukri.com/code360/problems/bfs-in-graph_973002?topList=love-babbar-dsa-sheet-problems&leftPanelTab=0&utm_source=youtube&utm_medium=affiliate&utm_campaign=Lovebabbar&leftPanelTabValue=PROBLEM
 * Video 86
 */
public class GRF_086_BfsTraversalGraph {
	public static List<Integer> bfsTraversal(int n, List<List<Integer>> adj) {
		boolean isVisited[] = new boolean[n];
		Queue<Integer> queue = new LinkedList<>();
		queue.offer(0);
		isVisited[0] = true;
		List<Integer> res = new ArrayList<>();

		while (!queue.isEmpty()) {
			int node = queue.poll();
			res.add(node);

			List<Integer> list = adj.get(node);
			for (int adjNode : list) {
				if (!isVisited[adjNode]) {
					queue.offer(adjNode);
					isVisited[adjNode] = true;
				}
			}
		}
		return res;
	}
}
