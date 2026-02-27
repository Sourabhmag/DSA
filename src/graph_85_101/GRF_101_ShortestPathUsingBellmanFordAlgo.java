package graph_85_101;

import java.util.Arrays;
import java.util.List;

/**
 * @author smagdum
 * Problem - https://www.naukri.com/code360/problems/bellmon-ford_2041977?leftPanelTab=0&utm_source=youtube&utm_medium=affiliate&utm_campaign=Lovebabbar&leftPanelTabValue=PROBLEM
 * Video 101
 */
public class GRF_101_ShortestPathUsingBellmanFordAlgo {
	private static boolean process(List<List<Integer>> edges, double distance[]) {
		boolean flag = false;

		for (List<Integer> list : edges) {
			int u = list.get(0);
			int v = list.get(1);
			int w = list.get(2);

			if (distance[u] != 1e8 && distance[u] + w < distance[v]) {
				flag = true;
				distance[v] = distance[u] + w;
			}
		}
		return flag;
	}

	public static int[] bellmonFord(int n, int m, int src, List<List<Integer>> edges) {

		double distance[] = new double[n + 1];
		Arrays.fill(distance, 1e8);
		distance[src] = 0;

		for (int i = 1; i < n; i++) {
			process(edges, distance);
		}

		if (process(edges, distance)) {
			return new int[] { -1 };
		}

		int dist[] = new int[n + 1];
		int i = 0;
		for (double val : distance) {
			dist[i++] = (int) val;
		}
		return dist;
	}
}
