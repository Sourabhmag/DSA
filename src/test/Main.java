package test;

public class Main {
	public static int mul(int a, int b) {
		if (b <= 0) {
			return 0;
		}

		return a + mul(a, b - 1);
	}

	public int expo(int a, int b, int c) {
		if (b == 0) {
			return 1;
		}

		return ((a % c) * (expo(a, b - 1, c) % c)) % c;
	}

	public static void main(String[] args) {

	}
}
