package CodingPrograms;

// This solution is faster
public class CheckNumberIsPalindrome {

	public static void main(String[] args) {

		long originalNumber = 12321;
		long number = originalNumber;
		long lastDigit = 0;
		long reversedNumber = 0;

		while (number != 0) {
			lastDigit = number % 10;
			reversedNumber = reversedNumber * 10 + lastDigit;
			number = number / 10;
		}
		
		
		if (originalNumber - reversedNumber == 0) {
			System.out.println("Palindrome");
		}
	}

}
