package linkedList;

/**
 * @author smagdum
 * Problem - https://www.naukri.com/code360/problems/reverse-list-in-k-groups_983644?leftPanelTab=0%3Fsource%3Dyoutube&campaign=Lovebabbar_codestudio_26thjan&utm_source=youtube&utm_medium=affiliate&utm_campaign=Lovebabbar_codestudio_26thjan
 * Video - 46
 */
public class ReverseListInKGroups {
	static Node head = null;

	public static Node kReverse(Node head, int k) {

		if (head.next == null) {
			return head;
		}
		ReverseListInKGroups.head = head;
		Node temp = head;
		Node prev = null;
		boolean flag = true;
		while (temp.next != null) {
			for (int i = 0; i < k; i++) {
				if (temp.next != null) {
					temp = temp.next;
				} else if (i + 1 < k) {
					flag = false;
				}
			}

			if (flag) {
				prev = revK(k, prev);
			}
		}
		return ReverseListInKGroups.head;
	}

	public static Node revK(int k, Node prev) {
		Node ptr = ReverseListInKGroups.head;
		if (prev != null) {
			ptr = prev.next;
			if (prev.next == null) {
				return null;
			}
		}

		for (int i = 0; i < k - 1; i++) {
			Node temp = ptr.next;
			ptr.next = ptr.next.next;
			if (prev == null) {
				temp.next = ReverseListInKGroups.head;
				ReverseListInKGroups.head = temp;
			} else {
				Node temp2 = prev.next;
				prev.next = temp;
				temp.next = temp2;
			}
		}
		return ptr;
	}

	class Node {
		public int data;
		public Node next;

		Node() {
			this.data = 0;
			this.next = null;
		}

		Node(int data) {
			this.data = data;
			this.next = null;
		}

		Node(int data, Node next) {
			this.data = data;
			this.next = next;
		}
	}
}
