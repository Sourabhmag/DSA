package linkedList;

/**
 * @author smagdum
 * Problem - https://www.naukri.com/code360/problems/reverse-the-singly-linked-list_799897?source=youtube&campaign=Lovebabbarcodestudio_24thJan&utm_source=youtube&utm_medium=affiliate&utm_campaign=Lovebabbarcodestudio_24thJan
 * Video - 45
 */
public class ReverseLinkedList {
	class LinkedListNode<T> {
		T data;
		LinkedListNode<T> next;

		public LinkedListNode(T data) {
			this.data = data;
		}
	}

	public static LinkedListNode<Integer> reverseLinkedList(LinkedListNode<Integer> head) {
		if (head == null || head.next == null) {
			return head;
		}

		LinkedListNode<Integer> prev = head;
		LinkedListNode<Integer> curr = head.next;

		while (curr.next != null) {
			LinkedListNode<Integer> temp = curr.next;
			curr.next = prev;
			prev = curr;
			curr = temp;
		}
		curr.next = prev;
		head.next = null;
		return curr;
	}
}
