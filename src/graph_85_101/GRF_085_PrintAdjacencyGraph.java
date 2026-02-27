package graph_85_101;

import java.util.ArrayList;

/**
 * @author smagdum
 * Problem - https://www.naukri.com/code360/problems/create-a-graph-and-print-it_1214551?topList=love-babbar-dsa-sheet-problems&leftPanelTab=0&utm_source=youtube&utm_medium=affiliate&utm_campaign=Lovebabbar&leftPanelTabValue=PROBLEM
 * Video 85
 */
public class GRF_085_PrintAdjacencyGraph {
	public static int[][] printAdjacency(int n, int m, int[][] edges) {

		int row = edges.length;

		ArrayList<ArrayList<Integer>> ans = new ArrayList<>();
		for (int i = 0; i < n; i++) {
			ans.add(new ArrayList<>());
		}
		for (int i = 0; i < row; i++) {
			int u = edges[i][0];
			int v = edges[i][1];

			ans.get(u).add(v);
			ans.get(v).add(u);
		}

		int[][] res = new int[n][];
		for (int i = 0; i < n; i++) {
			ArrayList<Integer> list = ans.get(i);
			res[i] = new int[list.size() + 1];
			res[i][0] = i;
			for (int j = 0; j < list.size(); j++) {
				res[i][j + 1] = list.get(j);
			}
		}
		return res;
	}
}
