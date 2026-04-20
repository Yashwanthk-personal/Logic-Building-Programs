package CodingPrograms;

public class FirstAndLastDigitOfNumber {

	public static void main(String[] args) {

		int number = 12343;

		int first = 0;
		int last = number % 10;

		for (int i = 0; number > 0; i++) {

			if (number > 0 && number < 9)
				first = number;

			number = number / 10;
		}

		System.out.println("First Digit of the number is: " + first);
		System.out.println("Last Digit of the number is: " + last);

	}

	

}
