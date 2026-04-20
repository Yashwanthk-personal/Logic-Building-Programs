package CodingPrograms.ArrayPrograms;

import java.util.Arrays;

// Reverse Array by creating new array - Not Memory Optimized - Space Complexity O(n)
public class ReverseAnArrayElements1 {

	public static void main(String[] args) {

		int arrayInput[] = { 10, 20, 30, 40, 50, 60 };
		System.out.println("Input Array: " + Arrays.toString(arrayInput));

		int length = arrayInput.length - 1;
		int[] reversedArray = new int[length + 1];

		for (int i = length, j = 0; j <= length; i--, j++) {
			reversedArray[j] = arrayInput[i];
		}

		System.out.println(Arrays.toString(reversedArray));

		arrayInput = reversedArray;
		System.out.println("Reversed Array: " + Arrays.toString(arrayInput));

	}

}
