package CodingPrograms.StringPrograms;

public class PalindromeCheckUsingStringBuilder {

	public static void main(String[] args) {

		String palindrome = "MALAYALAM";

		String result = palindromeCheck(palindrome);
		System.out.println(result);
	}

	public static String palindromeCheck(String palindrome) {

		String reversedPalindrome = new StringBuilder(palindrome).reverse().toString();

		if (palindrome.equalsIgnoreCase(reversedPalindrome))
			return "Given String is a palindrome";
		else
			return "Given String is not a palindrome";
	}

}
