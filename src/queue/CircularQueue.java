package queue;

/**
 * @author smagdum
 * Problem - https://www.naukri.com/code360/problems/circular-queue_1170058?leftPanelTab=0%3Fsource%3Dyoutube&campaign=LoveBabbar_Codestudio&utm_source=youtube&utm_medium=affiliate&utm_campaign=LoveBabbar_Codestudio&leftPanelTabValue=PROBLEM
 * Video 60
 */
public class CircularQueue {
	int queue[];
	int size;
	int front;
	int rear;

	public CircularQueue(int n) {
		size = n;
		queue = new int[size];
		front = -1;
		rear = -1;
	}

	/*
	 * Enqueues 'X' into the queue. Returns true if it gets pushed into the stack,
	 * and false otherwise.
	 */
	public boolean enqueue(int value) {
		if ((rear + 1) % size == front) {
			return false;
		}
		if (front == -1) {
			front = 0;
			rear = 0;
		} else {
			rear = (rear + 1) % size;
		}
		queue[rear] = value;

		return true;
	}

	/*
	 * Dequeues top element from queue. Returns -1 if the stack is empty, otherwise
	 * returns the popped element.
	 */
	public int dequeue() {
		if (isEmpty()) {
			return -1;
		}

		int val = queue[front];
		if (front == rear) {
			front = -1;
			rear = -1;
		} else {
			front = (front + 1) % size;
		}
		return val;
	}

	public boolean isEmpty() {
		if (front == -1 && rear == -1) {
			return true;
		}
		return false;
	}
}
