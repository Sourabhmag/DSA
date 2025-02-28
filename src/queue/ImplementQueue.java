package queue;

import java.util.ArrayList;

/**
 * @author smagdum
 * Problem - https://www.naukri.com/code360/problems/queue-using-array-or-singly-linked-list_2099908?leftPanelTab=0%3Fsource%3Dyoutube&campaign=LoveBabbar_Codestudio&utm_source=youtube&utm_medium=affiliate&utm_campaign=LoveBabbar_Codestudio
 * Video 60
 */
public class ImplementQueue {
	ArrayList<Integer> queue;
	int front;
	int rear;

	ImplementQueue() {
		queue = new ArrayList<>();
		front = 0;
		rear = 0;
	}

	/*----------------- Public Functions of Queue -----------------*/

	boolean isEmpty() {
		if (front == rear) {
			return true;
		}
		return false;
	}

	void enqueue(int data) {
		queue.add(data);
		rear++;
	}

	int dequeue() {
		if (queue.isEmpty()) {
			return -1;
		}

		int val = queue.get(front);
		queue.set(front++, -1);
		if (front == rear) {
			front = 0;
			rear = 0;
			queue.clear();
		}
		return val;
	}

	int front() {
		if (queue.isEmpty()) {
			return -1;
		}
		return queue.get(front);
	}
}
