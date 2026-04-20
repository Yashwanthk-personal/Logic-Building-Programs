package CodingPrograms.StringPrograms;

import java.util.HashMap;
import java.util.Map;
import java.util.Map.Entry;

// Special Characters and Their Count - Relationship - Map Datastructure [Duplicate keys not allowed]
// Performance of Map is constant in Searching - O(1) Time Complexity
// Ignore number, alphabets, spaces
public class CountOfFrequencyOfSpecialCharactersInString {

	public static void main(String[] args) {

		String input = "#ya#sh0$0 7.@gmail.c@om$";

		if (input == null || input == "")
			System.out.println("Invalid input");

		Map<Character, Integer> map = new HashMap<Character, Integer>();

		for (char ch : input.toCharArray()) {
			// (!Character.isLetterOrDigit(ch) && ch != ' ') -> Updated condition
			// or this as well -> String.valueOf(ch).matches("[^a-zA-Z0-9 ]")
			// Exclude alphanumeric characters
			if (!((ch >= 'a' && ch <= 'z') || (ch >= 'A' && ch <= 'Z') || (ch >= '0' && ch <= '9') || (ch == ' ')))
				map.put(ch, map.getOrDefault(ch, 0) + 1);
		}

		for (Entry<Character, Integer> eachMap : map.entrySet()) {
			if (eachMap.getValue() > 1)
				System.out.println(eachMap.getKey() + " -> " + eachMap.getValue());
		}

	}

}
