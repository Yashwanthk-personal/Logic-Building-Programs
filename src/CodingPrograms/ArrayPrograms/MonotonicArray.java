package CodingPrograms.ArrayPrograms;

public class MonotonicArray {

	/**
	 * If all the elements in the array are either increasing or decreasing
	 * [1,2,3,4,5,6,7] or [7,6,5,4,3,2,1] - monotonic [1,2,3,2,1] - non-monotonic
	 */
	public static void main(String[] args) {

		int[] inputArray = { 1, 2, 3, 4, 5, 6 };

		boolean increasing = true, decreasing = true; // assumed input is not monotonic

		for (int i = 1; i < inputArray.length; i++) {
			if (inputArray[i - 1] < inputArray[i])
				decreasing = false;
			else if (inputArray[i - 1] > inputArray[i])
				increasing = false;
		}

		String result = (increasing && decreasing) ? "Non-Monotonic"
				: increasing ? "Monotonic" : decreasing ? "Monotonic" : "Non-monotonic";

		System.out.println("Is given array is monotonic? - " + result);
	}

}
