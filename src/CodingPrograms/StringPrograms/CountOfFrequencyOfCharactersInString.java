package CodingPrograms.StringPrograms;

import java.util.HashMap;
import java.util.Map;
import java.util.Map.Entry;

// Characters and Their Count - Relationship - Map Datastructure [Duplicate keys not allowed]
// Performance of Map is constant in Searching - O(1) Time Complexity
public class CountOfFrequencyOfCharactersInString {

	public static void main(String[] args) {

		String input = "Malayalam";

		if (input == null || input == "")
			System.out.println("Invalid input");

		Map<Character, Integer> frequencyMap = new HashMap<Character, Integer>();

		for (char ch : input.toCharArray()) {

			if (ch != ' ') {
				frequencyMap.put(ch, frequencyMap.getOrDefault(ch, 0) + 1);
			}

		}

		for (Entry<Character, Integer> eachMap : frequencyMap.entrySet()) {
			if (eachMap.getValue() > 1)
				System.out.println(eachMap.getKey() + " -> " + eachMap.getValue());
		}

	}

}
