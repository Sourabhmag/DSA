package trie;

import java.util.ArrayList;

/**
 * @author smagdum
 * Problem - https://www.naukri.com/code360/problems/implement-a-phone-directory_1062666?topList=love-babbar-dsa-sheet-problems&leftPanelTab=0&utm_source=youtube&utm_medium=affiliate&utm_campaign=Lovebabbar&leftPanelTabValue=PROBLEM
 * Video 81
 */
public class ImplementPhoneDirectory {
	static class TrieNode {
		char data;
		TrieNode[] childArr = new TrieNode[26];
		boolean isTerminal = false;

		public TrieNode(char ch) {
			this.data = ch;
		}
	}

	static TrieNode trie;

	public static void insert(String word, int i, TrieNode root) {
		if (i >= word.length()) {
			root.isTerminal = true;
			return;
		}

		int index = word.charAt(i) - 'a';
		if (root.childArr[index] == null) {
			root.childArr[index] = new TrieNode(word.charAt(i));
		}
		insert(word, i + 1, root.childArr[index]);
	}

	public static void getWords(TrieNode root, StringBuilder sb, ArrayList<String> ans) {
		if (root.isTerminal) {
			ans.add(sb.toString());
		}

		for (char ch = 'a'; ch <= 'z'; ch++) {
			TrieNode child = root.childArr[ch - 'a'];
			if (child != null) {
				sb.append(child.data);
				getWords(child, sb, ans);
				sb.deleteCharAt(sb.length() - 1);
			}
		}
	}

	public static void getResult(String query, int index, TrieNode root, StringBuilder prefix,
			ArrayList<ArrayList<String>> result) {
		if (index >= query.length())
			return;

		char ch = query.charAt(index);
		int idx = ch - 'a';
		TrieNode child = root.childArr[idx];

		if (child == null)
			return;

		prefix.append(ch);
		ArrayList<String> suggestions = new ArrayList<>();
		getWords(child, new StringBuilder(prefix), suggestions);
		result.add(suggestions);

		getResult(query, index + 1, child, prefix, result);
	}

	public static ArrayList<ArrayList<String>> phoneDirectory(ArrayList<String> contactList, String queryStr) {
		trie = new TrieNode('\0');

		for (String contact : contactList) {
			insert(contact, 0, trie);
		}

		ArrayList<ArrayList<String>> result = new ArrayList<>();
		getResult(queryStr, 0, trie, new StringBuilder(), result);
		return result;
	}
}
