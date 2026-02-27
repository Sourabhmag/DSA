package linkedList;

import java.util.HashSet;
import java.util.Set;

/**
 * @author smagdum
 * Problem - https://www.naukri.com/code360/problems/circularly-linked_1070232?source=youtube&campaign=Lovebabbar_codestudio_26thjan&utm_source=youtube&utm_medium=affiliate&utm_campaign=Lovebabbar_codestudio_26thjan
 * Video 46
 */
public class CircularlyLinked {
	public static boolean isCircular(Node<Integer> head) {
		// Write your code here.
		if (head == null) {
			return true;
		}

		if (head.next == null) {
			return false;
		}

		Set<Integer> set = new HashSet<>();
		Node<Integer> temp = head.next;
		while (temp != null && temp != head) {
			if (set.contains(temp.data)) {
				return false;
			}
			set.add(temp.data);
			temp = temp.next;
		}

		if (temp == head) {
			return true;
		} else {
			return false;
		}
	}
}

 class Node <T>{

	T data;
	Node next;
	Node random;

	Node(T data) {
		this.data = data;
		this.next = null;
		this.random = null;
	}
};
