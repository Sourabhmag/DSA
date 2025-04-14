package linkedList;

/**
 * @author smagdum
 * Problem - https://leetcode.com/problems/remove-nth-node-from-end-of-list/
 */
public class RemoveNthNodeFromEnd {
	public class ListNode {
		int val;
		ListNode next;

		ListNode() {
		}

		ListNode(int val) {
			this.val = val;
		}

		ListNode(int val, ListNode next) {
			this.val = val;
			this.next = next;
		}
	}

	public ListNode removeNthFromEnd(ListNode head, int n) {
		if (head == null) {
			return head;
		}

		if (head.next == null && n == 1) {
			return null;
		}
		ListNode fast = head;
		for (int i = 1; i <= n; i++) {
			if (fast == null) {
				return head;
			}
			fast = fast.next;
		}

		ListNode slow = head;
		if (fast == null) {
			return slow.next;
		}
		while (fast.next != null) {
			fast = fast.next;
			slow = slow.next;
		}

		slow.next = slow.next.next;

		return head;
	}
}
