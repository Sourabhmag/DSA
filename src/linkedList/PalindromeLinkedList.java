package linkedList;

/**
 * @author smagdum
 * Problem - https://www.geeksforgeeks.org/problems/check-if-linked-list-is-pallindrome/1
 * Approach 1 - take arraylist and add all elements in arraylist. then do write palindrom code
 * Approach 2 - 
 * 		1) Find mid of linked list
 * 		2) Then reverse the linked list from the mid
 * 		3) then check for palindrome
 * 		4) Reverse the linked list from mid
 * 
 * Video 50
 */
public class PalindromeLinkedList {
	static Node getMid(Node head) {
		Node slow = head;
		Node fast = head;

		while (fast.next != null) {
			fast = fast.next;
			if (fast.next != null) {
				fast = fast.next;
				slow = slow.next;
			}
		}
		// System.out.println(slow.data);
		// System.out.println(slow.next.data);
		return slow;
	}

	static void reverseLinkedList(Node head) {
		Node temp = head.next;
		while (temp.next != null) {
			Node temp1 = temp.next;
			temp.next = temp1.next;
			temp1.next = head.next;
			head.next = temp1;
		}

	}

	static boolean isPalindrome(Node head) {
		if (head.next == null) {
			return true;
		}
		Node mid = getMid(head);
		reverseLinkedList(mid);

		Node temp1 = head;
		Node temp2 = mid.next;

		while (temp2 != null) {
			if (temp1.data != temp2.data) {
				return false;
			}
			temp1 = temp1.next;
			temp2 = temp2.next;
		}
		reverseLinkedList(mid);
		return true;
	}
}
