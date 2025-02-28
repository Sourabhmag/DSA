package queue;

/**
 * @author smagdum
 * Problem - https://www.naukri.com/code360/problems/deque_1170059?leftPanelTab=0%3Fsource%3Dyoutube&campaign=LoveBabbar_Codestudio&utm_source=youtube&utm_medium=affiliate&utm_campaign=LoveBabbar_Codestudio&leftPanelTabValue=PROBLEM
 * Video 60
 */
public class ImplementDeque {
	class Node {
		int data;
		Node next;
		Node prev;

		public Node(int data) {
			this.data = data;
		}
	}

	Node front;
	Node rear;
	int size;
	int count;

	public ImplementDeque(int n) 
    {
        front = null;
        rear = null;
        size = n;
        count = 0;
    }

	// Pushes 'X' in the front of the deque. Returns true if it gets pushed into the
	// deque, and false otherwise.
	public boolean pushFront(int x) {
		if (count == size) {
			return false;
		}

		Node newNode = new Node(x);
		if (front == null && rear == null) {
			front = newNode;
			rear = front;
		} else {
			newNode.next = front;
			front.prev = newNode;
			front = newNode;
		}
		count++;
		return true;
	}

	// Pushes 'X' in the back of the deque. Returns true if it gets pushed into the
	// deque, and false otherwise.
	public boolean pushRear(int x) {
		if (count == size) {
			return false;
		}

		Node newNode = new Node(x);
		if (front == null && rear == null) {
			front = newNode;
			rear = front;
		} else {
			rear.next = newNode;
			newNode.prev = rear;
			rear = newNode;
		}
		count++;
		return true;
	}

	// Pops an element from the front of the deque. Returns -1 if the deque is
	// empty, otherwise returns the popped element.
	public int popFront() {
		if (count == 0) {
			return -1;
		}

		int val = front.data;
		front = front.next;
		if (front != null) {
			front.prev = null;
		} else {
			rear = null;
		}
		count--;
		return val;
	}

	// Pops an element from the back of the deque. Returns -1 if the deque is empty,
	// otherwise returns the popped element.
	public int popRear() {
		if (count == 0) {
			return -1;
		}

		int val = rear.data;
		rear = rear.prev;
		if (rear != null) {
			rear.next = null;
		} else {
			front = null;
		}
		count--;
		return val;
	}

	// Returns the first element of the deque. If the deque is empty, it returns -1.
	public int getFront() {
		if (front == null) {
			return -1;
		}

		return front.data;
	}

	// Returns the last element of the deque. If the deque is empty, it returns -1.
	public int getRear() {
		if (rear == null) {
			return -1;
		}

		return rear.data;
	}

	// Returns true if the deque is empty. Otherwise returns false.
	public boolean isEmpty() {
		if (count == 0) {
			return true;
		}
		return false;
	}

	// Returns true if the deque is full. Otherwise returns false.
	public boolean isFull() {
		if (count == size) {
			return true;
		}
		return false;
	}
}
