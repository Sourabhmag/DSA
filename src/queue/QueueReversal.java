package queue;

import java.util.Queue;

/**
 * @author smagdum
 * Problem - https://www.geeksforgeeks.org/problems/queue-reversal/1
 * Video 61
 */
public class QueueReversal {
	public void reverse(Queue<Integer> queue) {
		if (queue.isEmpty()) {
			return;
		}

		int val = queue.poll();
		reverse(queue);
		queue.offer(val);
	}

	public Queue<Integer> reverseQueue(Queue<Integer> queue) {
		reverse(queue);
		return queue;
	}
}
