package assessment1;

public class CountOfObjects {

	static int count = 0;

	CountOfObjects() {
		count++;

	}

	public static void main(String[] args) {

		CountOfObjects CS = new CountOfObjects();

		CountOfObjects CS1 = new CountOfObjects();

		CountOfObjects CS2 = new CountOfObjects();

		CountOfObjects CS3 = new CountOfObjects();

		CountOfObjects CS4 = new CountOfObjects();

		CountOfObjects CS5 = new CountOfObjects();

		System.out.println("The count of onjects :" + count);

	}

}
