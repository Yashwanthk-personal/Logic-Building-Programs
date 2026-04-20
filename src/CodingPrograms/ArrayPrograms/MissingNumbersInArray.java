package CodingPrograms.ArrayPrograms;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class MissingNumbersInArray {

	public static void main(String[] args) {
		int[] arr = { 4, 3, 2, 7, 8, 2, 3, 1 };
		List<Integer> result = new ArrayList<>();

		// Mark visited numbers
		for (int i = 0; i < arr.length; i++) {
			int index = Math.abs(arr[i]) - 1;

			if (arr[index] > 0) // -3, -2, -1, -6, -7, -2, 0
				arr[index] = -arr[index];
			
			System.out.println(Arrays.toString(arr));

		}

		// Find missing numbers
		for (int i = 0; i < arr.length; i++) {
			// Finding number which is not assingned with -ve sign
			if (arr[i] > 0) {
				result.add(i + 1);
			}
		}

		System.out.println("Missing Numbers: " + result);
	}

}
