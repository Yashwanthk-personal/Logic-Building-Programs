package CodingPrograms.ArrayPrograms;

import java.util.*;

public class MissingNumbersRange {
	public static void main(String[] args) {

		int[] arr = { 1, 3, 5, 6, 8, 9, 11, 13, 15, 17, 20 };
		int max = 20;

		Set<Integer> set = new LinkedHashSet<>();

		// Add all elements to set
		for (int num : arr) {
			set.add(num);
		}
		System.out.println("Existing values in Set: " + set);

		// Find missing numbers
		List<Integer> result = new ArrayList<>();

		for (int i = 1; i <= max; i++) {
			if (!set.contains(i)) {
				result.add(i);
			}
		}
		System.out.println("Missing Numbers: " + result);
	}
}
