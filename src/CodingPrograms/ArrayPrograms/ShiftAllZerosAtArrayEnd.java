package CodingPrograms.ArrayPrograms;

import java.util.Arrays;

// O(n) - Time Complexity and also using 2 Pointers Reference
public class ShiftAllZerosAtArrayEnd {

	public static void main(String[] args) {

		int[] array = { 0, 1, 0, 0, 9, 5, 4, 0, 2, 0, 1, 0, 6, 0, 10, 0 };
		int temp, putNonZeroElementHere = 0;

		for (int current = 0; current < array.length; current++) {

			if (array[current] != 0) {
				temp = array[putNonZeroElementHere];
				array[putNonZeroElementHere] = array[current];
				array[current] = temp;

				putNonZeroElementHere++;
			}

		}

		System.out.println(Arrays.toString(array));
	}

}
