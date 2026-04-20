package CodingPrograms.ArrayPrograms;

import java.util.Arrays;

public class shiftAllZerosAtEndOfArray {

	public static void main(String[] args) {

		int[] array = { 0, 1, 9, 8, 0, 0, 2, 7, 0, 6, 0 };
		int i = 0;

		// placeing all non-zero elements from the beginning
		for (int num : array) {
			if (num != 0) {
				array[i++] = num;
			}
		}

		System.out.println(Arrays.toString(array));

		// until end we are filling 0 into any array
		while (i < array.length) {
			array[i++] = 0;
		}

		System.out.println(Arrays.toString(array));

	}
}
