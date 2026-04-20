package CodingPrograms.StringPrograms;

public class SeperateNumbersFromString {

	public static void main(String[] args) {

		String input = "Yashwanth@1998k";

		StringBuilder numbers = new StringBuilder();
		StringBuilder alphabets = new StringBuilder();

		for (char ch : input.toCharArray()) {

			if (Character.isDigit(ch))
				numbers.append(ch);
			else if (Character.isAlphabetic(ch))
				alphabets.append(ch);
		}

		System.out.println(numbers.toString());
		System.out.println(alphabets.toString());
	}

}
