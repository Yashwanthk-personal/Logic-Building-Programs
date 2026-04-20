package CodingPrograms.ArrayPrograms;

import java.util.Arrays;

// Without creating 2nd array - Two pointer approach
public class ReverseAnArrayElements2 {

	public static void main(String[] args) {

		int arrayInput[] = { 10, 20, 30, 40, 50, 60 };
		int length = arrayInput.length - 1;
		int temp;

		// or left <= length/2 - Condition
		for (int left = 0, right = length; left <= right; left++, right--) {

			temp = arrayInput[right];
			arrayInput[right] = arrayInput[left];
			arrayInput[left] = temp;

		}

		System.out.println(Arrays.toString(arrayInput));
	}

}
