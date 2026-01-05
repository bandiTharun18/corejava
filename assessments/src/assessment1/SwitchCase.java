package assessment1;

import java.util.Scanner;

public class SwitchCase {

	static String getDay(int day) {
		return switch (day) {

		case 1 -> "MONDAY";
		case 2 -> "TUESDAY";
		case 3 -> "WEDNESDAY";
		case 4 -> "THURSDAY";
		case 5 -> "FRIDAY";
		case 6 -> "SATURDAY";
		case 7 -> "MONDAY";
		default -> "IN VALID INPUT";
		};
	}

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the number : ");
		int x = sc.nextInt();

		String day = getDay(x);
		System.out.println("day is : " + x + " : " + day);
		sc.close();
	}
}