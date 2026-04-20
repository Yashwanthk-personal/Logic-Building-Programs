package CodingPrograms.StringPrograms;

public class TitleCaseConversion {

	public static void main(String[] args) {

		String input = "automation testing with java";

		StringBuilder titleCase = new StringBuilder();

		String[] words = input.split(" ");

		for (String word : words) {

			titleCase.append(Character.toUpperCase(word.charAt(0))).append(word.substring(1)).append(" ");

		}

		System.out.println(titleCase);
	}

}
