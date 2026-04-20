package CodingPrograms;

// 123 -> 321, -125 -> -521, & 120 -> 21
public class ReverseInteger {

	public static void main(String[] args) {
		int lastDigit;
		int number = -12340800;
		System.out.println("Reverse given number: " + number);
		int reversedNumber = 0;

		while (number != 0) {
			lastDigit = number % 10;

			// Check for Overflow
			if (lastDigit > Integer.MAX_VALUE / 10 || (lastDigit == Integer.MAX_VALUE && lastDigit > 7)) {
				System.out.println(0);
				System.exit(0);
			}

			// Check for Underflow
			if (lastDigit < Integer.MIN_VALUE / 10 || (lastDigit == Integer.MIN_VALUE && lastDigit < -8)) {
				System.out.println(0);
				System.exit(0);
			}

			reversedNumber = (reversedNumber * 10) + lastDigit;

			number = number / 10;
		}

		System.out.println("Reversed number is: " + reversedNumber);
	}

}
