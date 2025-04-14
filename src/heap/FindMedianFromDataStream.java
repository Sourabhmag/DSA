package heap;

import java.util.Collections;
import java.util.PriorityQueue;

/**
 * @author smagdum
 * Problem - https://leetcode.com/problems/find-median-from-data-stream/
 * Video 77
 */
public class FindMedianFromDataStream {
	PriorityQueue<Integer> minHeap;
	PriorityQueue<Integer> maxHeap;
	double median = -1;

	public FindMedianFromDataStream() {
		minHeap = new PriorityQueue<>();
		maxHeap = new PriorityQueue<>(Collections.reverseOrder());
	}

	public int signum(int a, int b) {
		if (a == b) {
			return 0;
		} else if (a > b) {
			return 1;
		} else {
			return -1;
		}
	}

	public void addNum(int num) {
		switch (signum(maxHeap.size(), minHeap.size())) {
		case 0:
			if (num > median) {
				minHeap.offer(num);
				median = minHeap.peek();
			} else {
				maxHeap.offer(num);
				median = maxHeap.peek();
			}
			break;

		case 1:
			if (num > median) {
				minHeap.offer(num);
			} else {
				minHeap.offer(maxHeap.poll());
				maxHeap.offer(num);
			}
			median = ((double) (minHeap.peek() + maxHeap.peek())) / 2;
			break;

		case -1:
			if (num > median) {
				maxHeap.offer(minHeap.poll());
				minHeap.offer(num);
			} else {
				maxHeap.offer(num);
			}
			median = ((double) (minHeap.peek() + maxHeap.peek())) / 2;
			break;
		}
	}

	public double findMedian() {
		return median;
	}
}
