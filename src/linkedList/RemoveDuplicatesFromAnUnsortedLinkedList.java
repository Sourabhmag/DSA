package linkedList;

import java.util.HashSet;
import java.util.Set;

import linkedList.ReverseLinkedList.LinkedListNode;

/**
 * @author smagdum
 * Problem - https://www.naukri.com/code360/problems/remove-duplicates-from-unsorted-linked-list_1069331?source=youtube&campaign=YouTube_Lovebabbar29thJan&utm_source=youtube&utm_medium=affiliate&utm_campaign=YouTube_Lovebabbar29thJan
 * Video 48
 * Solve without using map( solve in n time and 1 space.)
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
