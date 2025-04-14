package trie;

/**
 * @author smagdum
 * Problem - https://www.naukri.com/code360/problems/implement-trie_631356?topList=love-babbar-dsa-sheet-problems&leftPanelTab=0&utm_source=youtube&utm_medium=affiliate&utm_campaign=Lovebabbar&leftPanelTabValue=PROBLEM
 * Video 79
 */
public class ImplementTrie {
	static class TrieNode {
		char ch;
		TrieNode letters[];
		boolean isTerminal;

		public TrieNode() {
			letters = new TrieNode[26];
			isTerminal = false;
		}

		public TrieNode(char ch) {
			this.ch = ch;
			letters = new TrieNode[26];
			isTerminal = false;
		}
	}
	// Initialize your data structure here

	static TrieNode root;

	ImplementTrie() {
		root = new TrieNode();
		for (int i = 0; i < root.letters.length; i++) {
			root.letters[i] = null;
		}
	}

	// Inserts a word into the trie
	public static void ins(String word, int i, TrieNode root) {
		if (i >= word.length()) {
			root.isTerminal = true;
			return;
		}

		char ch = word.charAt(i);
		int index = ch - 'a';
		TrieNode child;

		if (root.letters[index] == null) {
			child = new TrieNode(ch);
			root.letters[index] = child;
		} else {
			child = root.letters[index];
		}

		ins(word, i + 1, child);

	}

	public static void insert(String word) {
		ins(word, 0, root);
	}

	// Returns if the word is in the trie
	public static boolean find(String word, int i, TrieNode root) {
		if (i >= word.length()) {
			return root.isTerminal;
		}

		int index = word.charAt(i) - 'a';
		if (root.letters[index] != null) {
			if (i == word.length() - 1) {
				return root.letters[index].isTerminal;
			}
			return find(word, i + 1, root.letters[index]);
		} else {
			return false;
		}
	}

	public static boolean search(String word) {
		return find(word, 0, root);
	}

	// Returns if there is any word in the trie that starts with the given prefix
	public static boolean getPreFix(String word, int i, TrieNode root) {
		if (i >= word.length()) {
			return root.isTerminal;
		}

		int index = word.charAt(i) - 'a';
		if (root.letters[index] != null) {
			if (i == word.length() - 1) {
				return true;
			}
			return getPreFix(word, i + 1, root.letters[index]);
		} else {
			return false;
		}
	}

	public static boolean startsWith(String prefix) {
		return getPreFix(prefix, 0, root);
	}
}
