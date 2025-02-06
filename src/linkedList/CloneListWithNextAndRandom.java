package linkedList;

/**
 * @author smagdum
 * Problem - https://www.geeksforgeeks.org/problems/clone-a-linked-list-with-next-and-random-pointer/1
 * 
 * Approach 1 : use double while loop
 * 				TC - O(n^2)
 * 				SC - O(1)
 * 
 * Approach 2 : Use Map and store original node as key and clone node as value.
 * 				TC - O(n)
 * 				SC - O(n)
 * 
 * Approach 3 : 
 * 				1) Create clone LL with next pointer
 * 				2) Merge both LL
 * 				3) set random pointer
 * 				4) revert merged LL
 * 				TC - O(n)
 * 				SC - O(1)
 * Video - 52
 */
public class CloneListWithNextAndRandom {
	public Node createCloneLL(Node head) {
		Node cloneHead = new Node(head.data);
		Node cloneTail = cloneHead;
		Node temp = head.next;

		while (temp != null) {
			Node newNode = new Node(temp.data);
			cloneTail.next = newNode;
			cloneTail = newNode;
			temp = temp.next;
		}
		return cloneHead;
	}

	public void mergeLL(Node orignalHead, Node cloneHead) {
		Node orignal = orignalHead;
		Node clone = cloneHead;

		while (orignal != null) {
			Node orignalNext = orignal.next;
			orignal.next = clone;
			Node cloneNext = clone.next;
			clone.next = orignalNext;

			orignal = orignalNext;
			clone = cloneNext;
		}
	}

	public void setRandomPointers(Node orignalHead) {
		Node orignal = orignalHead;

		while (orignal != null) {
			Node clone = orignal.next;
			clone.random = null;
			if (orignal.random != null) {
				clone.random = orignal.random.next;
			}
			orignal = clone.next;
		}
	}

	public void revertMergedLL(Node orignalHead) {
		Node orignal = orignalHead;
		Node clone = orignal.next;

		while (orignal != null) {
			orignal.next = clone.next;
			clone.next = null;
			if (orignal.next != null) {
				clone.next = orignal.next.next;
				clone = clone.next;
			}
			orignal = orignal.next;
		}
	}

	public Node cloneLinkedList(Node head) {

		Node orignalHead = head;
		Node cloneHead = createCloneLL(head);
		mergeLL(orignalHead, cloneHead);
		setRandomPointers(orignalHead);
		revertMergedLL(orignalHead);
		return cloneHead;
	}
}
