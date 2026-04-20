package CodingPrograms.StringPrograms;

public class CheckStringContainsOnlyDigits {

	public static void main(String[] args) {

		String sentence = "2342634";

		if (sentence.matches("[\\d\\s]+"))
			System.out.println("Given string contains only the Digits");
		else
			System.out.println("The string contains non-digit characters.");
	}

}
