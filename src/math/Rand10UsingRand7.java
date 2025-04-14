package math;

/**
 * @author smagdum
 * Problem - https://leetcode.com/problems/implement-rand10-using-rand7/
 */
public class Rand10UsingRand7 {
	
	// this function implementation is already given in the question.
	int rand7() {
		return 0;
	}
	public int rand10() {
		int num;
		do {
			int row = rand7() - 1;
			int col = rand7();
			num = row * 7 + col;
		} while (num > 40);

		return (num % 10) + 1;
	}
}
