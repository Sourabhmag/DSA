package graph_85_101;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * @author smagdum
 * Problem - https://leetcode.com/problems/clone-graph/?envType=problem-list-v2&envId=oizxjoit
 */
public class CloneGraph {
	public Node cloneGraph(Node node) {
		if (node == null)
			return null;
		Map<Node, Node> visited = new HashMap<>();
		return dfs(node, visited);
	}

	private Node dfs(Node node, Map<Node, Node> visited) {
		if (visited.containsKey(node)) {
			return visited.get(node);
		}

		Node clone = new Node(node.val);
		visited.put(node, clone);

		for (Node neighbor : node.neighbors) {
			clone.neighbors.add(dfs(neighbor, visited));
		}

		return clone;
	}
	
	class Node {
	    public int val;
	    public List<Node> neighbors;
	    public Node() {
	        val = 0;
	        neighbors = new ArrayList<Node>();
	    }
	    public Node(int _val) {
	        val = _val;
	        neighbors = new ArrayList<Node>();
	    }
	    public Node(int _val, ArrayList<Node> _neighbors) {
	        val = _val;
	        neighbors = _neighbors;
	    }
	}
}