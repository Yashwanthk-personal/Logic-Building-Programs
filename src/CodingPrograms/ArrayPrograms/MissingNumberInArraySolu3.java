package CodingPrograms.ArrayPrograms;

public class MissingNumberInArraySolu3 {

	/**
	 * Only one number is missing in the Sequenced, unique numbers array 
	 * [1, 2, 4, 5, 6] - Find missing Number Here => 3 The numbers are unique and also in
	 * sequence
	 * Using Bitwise Operator - EXOR
	 */
	public static void main(String[] args) {
		int numbers[] = { 1, 2, 4, 5, 6 };
		int missingNumber = 0;
		
		for(int no: numbers) {
			missingNumber = missingNumber ^ no;
		}
		
		
		for(int i=0; i<=6; i++) {
			missingNumber = missingNumber ^ i;
		}
		
		System.out.println(missingNumber);
		
	}
}
