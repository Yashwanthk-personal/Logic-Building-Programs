package CodingPrograms;

public class CheckNumberIsPalindromeUsingStringClass {

	public static void main(String[] args) {
		long number = 1321;

		// Convert long/int/float/double into string using Wrapper class
		String numberInString = Long.toString(number);

		// Easy way to convert into string is concatenate with empty string
		// String numberInString1 = number + "";

		StringBuilder sb = new StringBuilder(numberInString);
//		StringBuilder reversedStringBuilder = sb.reverse();
		String reversedString = sb.reverse().toString();

		System.out.println(numberInString);
//		System.out.println(reversedStringBuilder);
		System.out.println(reversedString);

		if (reversedString.equals(numberInString)) // reversedStringBuilder.equals(numberInString);
			System.out.println("Palindrome!!");
		else
			System.out.println("Not a Palindromer!!");

	}

}
