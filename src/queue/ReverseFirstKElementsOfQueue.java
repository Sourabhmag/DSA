package queue;

import java.util.Queue;
import java.util.Stack;

/**
 * @author smagdum
 * Problem - https://www.geeksforgeeks.org/problems/reverse-first-k-elements-of-queue/1
 * Video 61
 */
public class ReverseFirstKElementsOfQueue {
	public Queue<Integer> modifyQueue(Queue<Integer> q, int k) {
		Stack<Integer> stack = new Stack<>();
		int n = q.size();
		int count = 0;
		while (count < k) {
			stack.push(q.poll());
			count++;
		}

		while (!stack.isEmpty()) {
			q.offer(stack.pop());
		}

		count = 0;
		while (count < n - k) {
			q.offer(q.poll());
			count++;
		}
		return q;
	}
}
