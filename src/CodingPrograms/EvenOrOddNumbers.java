package CodingPrograms;

public class EvenOrOddNumbers {

	public static void main(String[] args) {
		long number = 1234;

		String result = findEvenOrOddUsingOperator(number);
		System.out.println("Given number " + number + " is: " + result);

		result = findEvenOrOddUsingBitwiseOperator(number);
		System.out.println("Given number " + number + " is: " + result);

	}

	private static String findEvenOrOddUsingBitwiseOperator(long number) {
		// All the even numb binary code: last digit will be always 0, odd's will be 1
		// Bitwise AND -> will becomes 1 only when 1 & 1, rest all the combination it's
		// 0 [0&1, 1&0, 0&0]
		// "Odd & 1" => Last digit will be 1 and "Even & 1" => Last Digit will be 0

		if ((number & 1) == 1)
			return "Odd";
		else
			return "Even";
	}

	private static String findEvenOrOddUsingOperator(long number) {
		if (number % 2 == 0)
			return "Even";
		else
			return "Odd";
	}

}
