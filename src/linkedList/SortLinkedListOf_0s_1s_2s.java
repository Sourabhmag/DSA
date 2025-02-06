package linkedList;

/**
 * @author smagdum
 * Problem - https://www.naukri.com/code360/problems/sort-linked-list-of-0s-1s-2s_1071937?leftPanelTab=0%3Fsource%3Dyoutube&campaign=YouTube_Lovebabbar31stJan2021&utm_source=youtube&utm_medium=affiliate&utm_campaign=YouTube_Lovebabbar31stJan2021&leftPanelTabValue=SUBMISSION
 * Video 49
 */
public class SortLinkedListOf_0s_1s_2s {
	/**
	 * Approach 1 : Count number of 0's, 1's and 2's, then place all 0's then 1's and then 2's in LL. 
	 * 				TC - O(n) 
	 * 				SC - O(1)
	 * 
	 * @param head
	 * @return
	 */
	public static Node sortList(Node head) {
		int numberOfZero = 0;
		int numberOfOne = 0;
		int numberOfTwo = 0;

		Node temp = head;
		while (temp != null) {
			if (temp.data == 0) {
				numberOfZero++;
			} else if (temp.data == 1) {
				numberOfOne++;
			} else {
				numberOfTwo++;
			}
			temp = temp.next;
		}

		temp = head;
		while (temp != null) {
			if (numberOfZero > 0) {
				temp.data = 0;
				numberOfZero--;
			} else if (numberOfOne > 0) {
				temp.data = 1;
				numberOfOne--;
			} else {
				temp.data = 2;
				numberOfTwo--;
			}
			temp = temp.next;
		}
		return head;
	}

	/**
	 * Approach 2 : Create 3 separate LL for 0, 1 and 2. Then merge all LL.
	 * 				TC - O(n)
	 * 				SC - O(1)
	 * @param head
	 * @return
	 */
	public static Node sortList1(Node head) {
		// Write your code here
		Node zero = new Node(-1);
		Node one = new Node(-1);
		Node two = new Node(-1);
		Node zeroTail = zero;
		Node oneTail = one;
		Node twoTail = two;

		Node temp = head;
		while (temp != null) {
			if (temp.data == 0) {
				zeroTail.next = temp;
				zeroTail = temp;
			} else if (temp.data == 1) {
				oneTail.next = temp;
				oneTail = temp;
			} else {
				twoTail.next = temp;
				twoTail = temp;
			}
			temp = temp.next;
		}

		if (one.next != null) {
			zeroTail.next = one.next;
		} else {
			zeroTail.next = two.next;
		}
		oneTail.next = two.next;
		twoTail.next = null;
		return zero.next;
	}
}
