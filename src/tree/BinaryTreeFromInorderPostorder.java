package tree;

import java.util.TreeMap;

/**
 * @author smagdum
 * Problem - https://www.geeksforgeeks.org/problems/tree-from-postorder-and-inorder/1
 * Video 66
 */
public class BinaryTreeFromInorderPostorder {
	int index = 0;

	void nodeToIndexMapping(int inorder[], int n, TreeMap<Integer, Integer> nodeToIndex) {
		for (int i = 0; i < n; i++) {
			nodeToIndex.put(inorder[i], i);
		}
	}

	Node createTree(int[] inorder, int[] postorder, TreeMap<Integer, Integer> nodeToIndex, int start, int end, int n) {
		if (index < 0 || start > end) {
			return null;
		}
		// System.out.println("Index = "+index);
		int element = postorder[index];
		index--;
		Node node = new Node(element);
		int position = nodeToIndex.get(element);
		node.right = createTree(inorder, postorder, nodeToIndex, position + 1, end, n);
		node.left = createTree(inorder, postorder, nodeToIndex, start, position - 1, n);
		return node;
	}

	Node buildTree(int[] inorder, int[] postorder) {
		// code here
		int n = inorder.length;
		TreeMap<Integer, Integer> nodeToIndex = new TreeMap<>();
		nodeToIndexMapping(inorder, n, nodeToIndex);
		index = n - 1;
		Node root = createTree(inorder, postorder, nodeToIndex, 0, n - 1, n);
		return root;
	}
}
