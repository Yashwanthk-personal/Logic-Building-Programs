package CodingPrograms.StringPrograms;

import java.util.HashSet;
import java.util.Set;

public class CountUniqueKeyChangeInString {

	/**
	 * -> "abcdBc" - a -> b -> c -> d - 3 key changes [Cases insensitive]
	 * implemented lastKeySet - to ignore the key change repetition
	 */
	public static void main(String[] args) {

		String input = "Yasahawanth";
		int count = 0;
		Set<Character> lastKeySet = new HashSet<Character>();

		char lastKey = Character.toLowerCase(input.toCharArray()[0]);
		lastKeySet.add(lastKey);

		for (int i = 1; i < input.length() - 1; i++) {

			char currentKey = input.toCharArray()[i];
			currentKey = Character.toLowerCase(currentKey);

			if (!lastKeySet.contains(currentKey)) {
				count++;
				lastKeySet.add(currentKey);
			}
		}

		System.out.println("Total number of keys changes is: " + count);
	}

}
