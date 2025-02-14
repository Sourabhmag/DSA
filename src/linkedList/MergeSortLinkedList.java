package linkedList;

/**
 * @author smagdum
 * Problem - https://www.naukri.com/code360/problems/mergesort-linked-list_630514?leftPanelTab=0%3Fsource%3Dyoutube&campaign=YouTube_CodestudioLovebabbar5thfeb&utm_source=youtube&utm_medium=affiliate&utm_campaign=YouTube_CodestudioLovebabbar5thfeb&leftPanelTabValue=PROBLEM
 * Video 53
 */
public class MergeSortLinkedList {
	public static Node<Integer> getMid(Node<Integer> head) {
		Node<Integer> slow = head;
		Node<Integer> fast = head;

		while (fast.next != null && fast.next.next != null) {
			slow = slow.next;
			fast = fast.next.next;
		}

		return slow;
	}

	public static Node<Integer> mergeTwoSortedLL(Node<Integer> left, Node<Integer> right) {
		if (left == null) {
			return right;
		}

		if (right == null) {
			return left;
		}

		Node<Integer> ans = new Node<Integer>(-1);
		Node<Integer> temp = ans;
		while (left != null && right != null) {
			if (left.data < right.data) {
				temp.next = left;
				temp = left;
				left = left.next;
			} else {
				temp.next = right;
				temp = right;
				right = right.next;
			}
		}

		while (left != null) {
			temp.next = left;
			temp = left;
			left = left.next;
		}

		while (right != null) {
			temp.next = right;
			temp = right;
			right = right.next;
		}

		ans = ans.next;
		return ans;
	}

	public static Node<Integer> mergeSort(Node<Integer> head) {
		if (head == null || head.next == null) {
			return head;
		}

		Node<Integer> mid = getMid(head);
		Node<Integer> left = head;
		Node<Integer> right = mid.next;
		mid.next = null;

		left = mergeSort(left);
		right = mergeSort(right);

		Node<Integer> result = mergeTwoSortedLL(left, right);
		return result;
	}
}
