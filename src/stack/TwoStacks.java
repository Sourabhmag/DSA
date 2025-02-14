package stack;

/**
 * @author smagdum
 * Problem - https://www.naukri.com/code360/problems/two-stacks_983634?leftPanelTab=0%3Fsource%3Dyoutube&campaign=YouTube_CodestudioLovebabbar5thfeb&utm_source=youtube&utm_medium=affiliate&utm_campaign=YouTube_CodestudioLovebabbar5thfeb
 * Video 54
 */
public class TwoStacks {
	private int arr[];
	private int top1;
	private int top2;
	private int size;

	public TwoStacks(int s) {
		arr = new int[s];
		top1 = -1;
		top2 = -1;
		size = s;

	}

	// Push in stack 1.
	public void push1(int num) {
		if (top1 + top2 < size - 2) {
			top1++;
			arr[top1] = num;
		}
	}

	// Push in stack 2.
	public void push2(int num) {
		if (top1 + top2 < size - 2) {
			top2++;
			arr[size - top2 - 1] = num;
		}
	}

	// Pop from stack 1 and return popped element.
	public int pop1() {
		if (top1 == -1) {
			return -1;
		} else {
			return arr[top1--];
		}

	}

	// Pop from stack 2 and return popped element.
	public int pop2() {
		if (top2 == -1) {
			return -1;
		} else {
			return arr[size - top2-- - 1];
		}
	}
}
