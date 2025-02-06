package linkedList;

import linkedList.ReverseLinkedList.LinkedListNode;

/**
 * @author smagdum
 * Problem - https://www.naukri.com/code360/problems/merge-two-sorted-linked-lists_800332?leftPanelTab=0%3Fsource%3Dyoutube&campaign=YouTube_Lovebabbar31stJan2021&utm_source=youtube&utm_medium=affiliate&utm_campaign=YouTube_Lovebabbar31stJan2021&leftPanelTabValue=PROBLEM
 * Video 49
 */
public class MergeTwoSortedLinkedLists {
	public static void sort(LinkedListNode<Integer> first, LinkedListNode<Integer> second) {
		LinkedListNode<Integer> temp1 = first;
		LinkedListNode<Integer> temp2 = second;

		while (temp1.next != null && temp2 != null) {
			if (temp2.data >= temp1.data && temp2.data <= temp1.next.data) {
				LinkedListNode<Integer> temp = temp2;
				temp2 = temp2.next;
				temp.next = temp1.next;
				temp1.next = temp;
			} else {
				temp1 = temp1.next;
			}
		}

		if (temp2 != null) {
			temp1.next = temp2;
		}
	}

	public static LinkedListNode<Integer> sortTwoLists(LinkedListNode<Integer> first, LinkedListNode<Integer> second) {
		if (first == null) {
			return second;
		}

		if (second == null) {
			return first;
		}

		if (first.data <= second.data) {
			sort(first, second);
			return first;
		} else {
			sort(second, first);
			return second;
		}
	}
}
