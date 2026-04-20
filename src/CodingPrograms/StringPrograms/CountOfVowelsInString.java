package CodingPrograms.StringPrograms;

public class CountOfVowelsInString {

	// a, e, i, o, u - vowels - using charAt() - String class method
	public static void main(String[] args) {

		String input = "HEllo World";
		String vowels = "aeiouAEIOU";
		int count = 0;

		for (int i = 0; i < input.length(); i++) {

			if (vowels.indexOf(input.charAt(i)) != -1)
				count++;

		}

		System.out.println(input + ": Number of vowels found in String - " + count);

	}

}
