package CodingPrograms.StringPrograms;

import java.util.HashSet;
import java.util.Set;

public class CheckStringIsPangramWithCollectionSet {

	/**
	 * The quick brown fox jumps over the lazy dog -> Pangram String [Contains all
	 * 26 alphabets] Checks for the Pangram String Case insensitive search - keep it
	 * lowercase Lenght of String >= 26 Traverse and check for all the alphabets in
	 * string [indexOf('char')-> returns 1 if exists or else -1] if -1 returns, then
	 * this string is not a pangram.
	 */
	public static void main(String[] args) {
		String input = "The Quick brown fox jumps over the lazy dog";
		System.out.println(input);

		boolean result = checkPangram(input);
		System.out.println("The given input string is pangram?? -> " + result);
	}

	private static boolean checkPangram(String input) {

		Set<Character> set = new HashSet<Character>();

		char[] inputArray = input.toLowerCase().toCharArray();

		for (char c : inputArray) {
			if (Character.isAlphabetic(c))
				set.add(c);
		}

		if (set.size() == 26)
			return true;
		else
			return false;
	}

}
