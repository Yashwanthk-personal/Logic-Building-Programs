package CodingPrograms.ArrayPrograms;

public class LinearSearchingInArray {

	public static void main(String[] args) {

		int array[] = { 10, 20, 30, 40, 5, 60 };
		int key = 5; // Need to find this number in Array
		boolean isPresent = false;
		int foundAtIndex = -1;

		// Linear Searching - searched each and every elements of array
		// Time Complexity - O(n) -> n is nothing but the size of array
		for (int i = 0; i < array.length; i++) {

			if (array[i] == key) {
				isPresent = true;
				foundAtIndex = i;
				break;
			}
			
		}

		if (isPresent)
			System.out.println(key + " - Number found at an index: " + foundAtIndex);
		else
			System.out.println(key + " - Number is not present inside the array");

	}

}
