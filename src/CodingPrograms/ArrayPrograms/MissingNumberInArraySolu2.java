package CodingPrograms.ArrayPrograms;

public class MissingNumberInArraySolu2 {

	/**
	 * Only one number is missing in the Sequenced, unique numbers array 
	 * [1, 2, 4, 5, 6] - Find missing Number Here => 3 The numbers are unique and also in
	 * sequence
	 */
	public static void main(String[] args) {
		int numbers[] = { 1, 2, 4, 5, 6 };

		// n = totalNumbers = 6 [Corrected Range - One Number is missing in between]
		int totalSumOfAllNumber = (6*(6+1))/2;
		System.out.println(totalSumOfAllNumber);
		
		int totalSumOfGivenArray = 0;
		for (int i = 0; i < numbers.length; i++) {
			totalSumOfGivenArray = totalSumOfGivenArray + numbers[i];
		}
		System.out.println(totalSumOfGivenArray);
		
		int missingNumber = totalSumOfAllNumber - totalSumOfGivenArray;
		System.out.println(missingNumber);
	}
}
