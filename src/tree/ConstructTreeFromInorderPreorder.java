package tree;

import java.util.TreeMap;

/**
 * @author smagdum
 * Problem - https://www.geeksforgeeks.org/problems/construct-tree-1/1
 * Video 66
 */
public class ConstructTreeFromInorderPreorder {
	static int index = 0;

	public static void mapNodeToIndex(int inorder[], TreeMap<Integer, Integer> nodeToIndexMap, int n) {
		for (int i = 0; i < n; i++) {
			nodeToIndexMap.put(inorder[i], i);
		}
	}

	public static Node createTree(int inorder[], int preorder[], TreeMap<Integer, Integer> nodeToIndexMap,
			int inOrderStartIndex, int inOrderLastIndex, int n) {
		if (index >= n || inOrderStartIndex > inOrderLastIndex) {
			return null;
		}

		int element = preorder[index];
		index++;
		Node node = new Node(element);
		int position = nodeToIndexMap.get(element);
		node.left = createTree(inorder, preorder, nodeToIndexMap, inOrderStartIndex, position - 1, n);
		node.right = createTree(inorder, preorder, nodeToIndexMap, position + 1, inOrderLastIndex, n);
		return node;
	}

	public static Node buildTree(int inorder[], int preorder[]) {
		int n = inorder.length;
		TreeMap<Integer, Integer> nodeToIndexMap = new TreeMap<>();
		mapNodeToIndex(inorder, nodeToIndexMap, n);
		Node ans = createTree(inorder, preorder, nodeToIndexMap, 0, n - 1, n);
		index = 0;
		return ans;
	}
}
