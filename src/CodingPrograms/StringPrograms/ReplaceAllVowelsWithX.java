package CodingPrograms.StringPrograms;

public class ReplaceAllVowelsWithX {

	public static void main(String[] args) {

		String input = "Yashwanth Krishna";

		bestApproach(input);
		
		byReplacingMethod(input);

	}
	
	private static void bestApproach(String input) {

		input = input.toLowerCase();

		StringBuilder output = new StringBuilder();

		for (char ch : input.toCharArray()) {

			if (ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u')
				output.append('x');
			else
				output.append(ch);

		}
		System.out.println(output);
	}

	// Not memory optimized - it'll same number of Objects as characters in String
	private static void byReplacingMethod(String input) {

		StringBuilder inputBuilder = new StringBuilder(input);
		
		for (char ch : input.toLowerCase().toCharArray()) {

			if (ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u')
				input = input.replace(ch, 'x');
		}
		
		System.out.println(input);
	}

	

}
