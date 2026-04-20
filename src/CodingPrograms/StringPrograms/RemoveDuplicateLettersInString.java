package CodingPrograms.StringPrograms;

import java.util.LinkedHashSet;
import java.util.Set;

// HashSet - Random Order output
// Treeset -> Order output - Alphabetical order or ascending order
// LinkedHashSet -> Order of insertion maintained.

// Uses Char[], StringBuilder, foreach Loop
public class RemoveDuplicateLettersInString {

	public static void main(String[] args) {

		// Set stores the unique elements, and also since we need to maintain in order
		// we need to use LinkedHashSet, can't use HashSet and TreeSet

		String input = "YASHWANTH MALAYALAM";
		StringBuilder resultString = new StringBuilder();
		Set<Character> setOfUniqueCharacters = new LinkedHashSet<Character>();

		char[] charArray = input.toCharArray();

		for (char eachChar : charArray) {
			if (setOfUniqueCharacters.add(eachChar))
				resultString.append(eachChar);
		}

		System.out.println(resultString);

	}

}
