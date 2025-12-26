package assessment1;

public class Methods1 {

	int add(int a, int b) {

		return a + b;
	}
	int sub(int a, int b) {
		return a - b;
	}
	int mul(int a, int b) {
		return a * b;
	}
	int div(int a, int b) {
		return a / b;
	}
	int mod(int a, int b) {
		return a % b;
	}
	public static void main(String[] args) {

		Methods1 B = new Methods1();

		int X = B.add(10, 40);
		int Y = B.sub(X, 20);
		int Z = B.mul(Y, 2);
		int W = B.div(Z, 2);
		int K = B.mod(W, 4);

		System.out.println("Addition       :" + X + "\n" + "Subtraction    :" + Y + "\n" + "Multiplication :" + Z + "\n"
				+ "Division       :" + W + "\n" + "Moduluse       :" + K);
	}
}
