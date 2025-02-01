package linkedList;

/**
 * @author smagdum
 * Problem - https://www.naukri.com/code360/problems/unique-sorted-list_2420283?leftPanelTab=0%3Fsource%3Dyoutube&campaign=YouTube_Lovebabbar29thJan&utm_source=youtube&utm_medium=affiliate&utm_campaign=YouTube_Lovebabbar29thJan
 * Video 48
 */
public class RemoveDuplicatesFromSortedLinkedList {
	public static Node uniqueSortedList(Node head) {
		if (head.next == null) {
			return head;
		}

		Node curr = head;
		while (curr.next != null) {
			if (curr.data == curr.next.data) {
				curr.next = curr.next.next;
			} else {
				curr = curr.next;
			}
		}

		return head;
	}
}
