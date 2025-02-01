package linkedList;

/**
 * @author smagdum
 * Problem - https://www.naukri.com/code360/problems/interview-shuriken-42-detect-and-remove-loop_241049?leftPanelTab=0%3Fsource%3Dyoutube&campaign=YouTube_codestudio_lovebabbar28thjan&utm_source=youtube&utm_medium=affiliate&utm_campaign=YouTube_codestudio_lovebabbar28thjan
 * Video - 47
 */
public class FloydCycleDetectionAlgorithm {
	public static Node isLoopPresent(Node head) {
		Node slow = head;
		Node fast = head;

		while (slow != null && fast != null) {
			fast = fast.next;
			if (fast != null) {
				fast = fast.next;
			}
			slow = slow.next;

			if (slow == fast) {
				return fast;
			}
		}

		return null;
	}

	public static Node getInterSection(Node head, Node fast) {

		Node slow = head;
		while (slow != fast) {
			slow = slow.next;
			fast = fast.next;
		}
		return slow;
	}

	public static Node removeLoop(Node head) {
		if (head == null) {
			return head;
		}
		Node loopNode = isLoopPresent(head);
		if (loopNode == null) {
			return head;
		}
		Node startingNode = getInterSection(head, loopNode);
		Node temp = startingNode;
		while (temp.next != startingNode) {
			temp = temp.next;
		}

		temp.next = null;
		return head;
	}
}
