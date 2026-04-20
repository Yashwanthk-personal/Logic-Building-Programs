package CodingPrograms.ArrayPrograms;

import java.util.Arrays;

public class BubbleSortDescendingorder {

	public static void main(String[] args) {

		int[] arr = { 64, 25, 12, 22, 11 };
		int length = arr.length;

		for (int i = 0; i < arr.length - 1; i++) {

			boolean swapped = false;

			for (int j = 0; j < arr.length - 1 - i; j++) {

				if (arr[j] < arr[j + 1]) {
					int temp = arr[j + 1];
					arr[j + 1] = arr[j];
					arr[j] = temp;
					swapped = true;
				}

			}

			if (!swapped)
				break;
		}

		System.out.println(Arrays.toString(arr));
	}

}
