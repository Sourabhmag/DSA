package linkedList;

import java.util.HashSet;
import java.util.Set;

import linkedList.ReverseLinkedList.LinkedListNode;

/**
 * @author smagdum
 * Problem - https://www.naukri.com/code360/problems/remove-duplicates-from-unsorted-linked-list_1069331?source=youtube&campaign=YouTube_Lovebabbar29thJan&utm_source=youtube&utm_medium=affiliate&utm_campaign=YouTube_Lovebabbar29thJan
 * Solve without using map( solve in n time and 1 space.)
 * 
 * Approach 1 : Use Set, while traversing the LL add elements in the Set and if any duplicate element found
 * 				then delete that node -> TC - O(n) SC - O(n)
 * 
 * Approach 2 : Sort the LL and then remove duplicates, as it is easy because all duplicates will be adjacent.
 * 				TC - O(nlogn)
 * 				SC - O(1)
 * 
 * Approach 3 : Use double for loop and implement it
 * 				TC - O(n^2)
 * 				SC - O(1)
 * 
 * Video 48
 */
public class RemoveDuplicatesFromAnUnsortedLinkedList {
	public static LinkedListNode<Integer> removeDuplicates(LinkedListNode<Integer> head) {
		if (head.next == null) {
			return head;
		}
		Set<Integer> set = new HashSet<>();
		LinkedListNode<Integer> curr = head;
		set.add(curr.data);
		while (curr.next != null) {
			if (set.contains(curr.next.data)) {
				curr.next = curr.next.next;
			} else {
				set.add(curr.next.data);
				curr = curr.next;
			}
		}
		return head;
	}
}
