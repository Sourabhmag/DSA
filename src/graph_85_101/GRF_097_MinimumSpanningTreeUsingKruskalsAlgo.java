package graph_85_101;

import java.util.ArrayList;
import java.util.Collections;

/**
 * @author smagdum
 * Problem - https://www.naukri.com/code360/problems/minimum-spanning-tree_631769?topList=love-babbar-dsa-sheet-problems&leftPanelTab=0&utm_source=youtube&utm_medium=affiliate&utm_campaign=Lovebabbar&leftPanelTabValue=PROBLEM
 * Video 97
 */
public class GRF_097_MinimumSpanningTreeUsingKruskalsAlgo {
	private static void setParent(int parent[], int n) {
		for (int i = 0; i < n; i++) {
			parent[i] = i;
		}
	}

	private static int findParent(int parent[], int node) {
		if (parent[node] == node) {
			return node;
		}

		return parent[node] = findParent(parent, parent[node]);
	}

	private static void union(int u, int v, int parent[], int rank[]) {
		u = findParent(parent, u);
		v = findParent(parent, v);

		if (rank[u] == rank[v]) {
			parent[u] = v;
			rank[v]++;
		} else if (rank[u] < rank[v]) {
			parent[u] = v;
		} else {
			parent[v] = u;
		}
	}

	public static int minimumSpanningTree(ArrayList<ArrayList<Integer>> edges, int n) {
		int res = 0;
		int parent[] = new int[n];
		int rank[] = new int[n];
		setParent(parent, n);

		Collections.sort(edges, (e1, e2) -> Integer.compare(e1.get(2), e2.get(2)));
		for (ArrayList<Integer> list : edges) {
			int u = findParent(parent, list.get(0));
			int v = findParent(parent, list.get(1));
			int w = list.get(2);

			if (u != v) {
				union(u, v, parent, rank);
				res += w;
			}
		}
		return res;
	}
}
