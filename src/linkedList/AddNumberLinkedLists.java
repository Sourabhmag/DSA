package linkedList;

/**
 * @author smagdum
 * Problem - https://www.geeksforgeeks.org/problems/add-two-numbers-represented-by-linked-lists/1
 * Video 51
 */
public class AddNumberLinkedLists {
	static Node reverseLinkedList(Node head) {
		Node temp = head;
		while (temp.next != null) {
			Node temp1 = temp.next;
			temp.next = temp1.next;
			temp1.next = head;
			head = temp1;
		}
		return head;
	}

	static Node addTwoLists(Node num1, Node num2) {
		while (num1.data == 0) {
			num1 = num1.next;
		}

		while (num2.data == 0) {
			num2 = num2.next;
		}

		num1 = reverseLinkedList(num1);
		num2 = reverseLinkedList(num2);

		Node temp1 = num1;
		Node temp2 = num2;
		int carry = 0;
		Node head = null;
		while (temp1 != null || temp2 != null || carry != 0) {

			int val1 = 0;
			if (temp1 != null) {
				val1 = temp1.data;
				temp1 = temp1.next;
			}

			int val2 = 0;
			if (temp2 != null) {
				val2 = temp2.data;
				temp2 = temp2.next;
			}
			int res = val1 + val2 + carry;
			carry = res / 10;

			Node temp = new Node(res % 10);
			temp.next = head;
			head = temp;
		}
		return head;
	}
}
