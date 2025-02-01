package linkedList;

/**
 * @author smagdum
 * Problem - https://www.naukri.com/code360/problems/middle-of-linked-list_973250?source=youtube&campaign=Lovebabbarcodestudio_24thJan&utm_source=youtube&utm_medium=affiliate&utm_campaign=Lovebabbarcodestudio_24thJan
 * Video 45
 * Rewrite the solution using fast and slow pointer
 */
public class MiddleOfLinkedList {
	public static Node findMiddle(Node head) {
		if (head.next == null) {
			return head;
		}

		int cnt = getLength(head);

		cnt /= 2;
		cnt++;

		Node temp = head;
		int pos = 1;
		while (pos < cnt) {
			pos++;
			temp = temp.next;
		}
		return temp;
	}

	public static int getLength(Node head) {
		Node temp = head;
		int cnt = 1;
		while (temp.next != null) {
			cnt++;
			temp = temp.next;
		}
		return cnt;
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
