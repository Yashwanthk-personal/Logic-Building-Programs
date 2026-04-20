package CodingPrograms.StringPrograms;

import java.util.LinkedHashSet;

public class RemoveDuplicatesInString {

	public static void main(String[] args) {

		String input = "Hello World, For all the IT Folks";

		normalMethod(input);
		
		usingSet(input);

	}

	private static void usingSet(String input) {

		LinkedHashSet<Character> output = new LinkedHashSet<Character>();
		
		char[] charArray = input.toCharArray();
		
		for (char ch : charArray) {
			output.add(ch);
		}
		
		System.out.println(output);
		
	}

	private static void normalMethod(String input) {
		StringBuilder outputString = new StringBuilder();

		for (int i = 0; i < input.length(); i++) {
			char currentChar = input.charAt(i);

			if (outputString.indexOf(String.valueOf(currentChar)) == -1)
				outputString.append(currentChar);
		}

		System.out.println(outputString.toString());
	}

}
