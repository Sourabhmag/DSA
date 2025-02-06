package linkedList;

import java.util.HashSet;
import java.util.Set;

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

 class Node {

	int data;
	Node next;
	Node random;

	Node(int data) {
		this.data = data;
		this.next = null;
		this.random = null;
	}
};
