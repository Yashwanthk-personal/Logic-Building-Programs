package CodingPrograms.ArrayPrograms;

public class LargestNumbersInArray {

	public static void main(String[] args) {

		int array[] = { 70, 20, 30, 40, 50, 60 };

		int largestNumber = array[0];
		int secondLargestNumber = 0;

		for (int number : array) {
			if (number > largestNumber) {
				secondLargestNumber = largestNumber;
				largestNumber = number;
			} else if (number > secondLargestNumber && number != largestNumber) {
				secondLargestNumber = number;
			}
		}

		System.out.println(largestNumber);
		System.out.println(secondLargestNumber);
	}

}
