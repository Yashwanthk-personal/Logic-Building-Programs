package CodingPrograms.ArrayPrograms;

public class MissingNumberInArraySolu1 {

	/**
	 * Only one number is missing in the Sequenced, unique numbers array [1, 2, 4,
	 * 5, 6] - Find missing Number Here => 3 The numbers are unique and also in
	 * sequence
	 */
	public static void main(String[] args) {
		int sum = 0, sum1 = 0;
		int[] a = { 1, 2, 4, 5, 6 };

		// Find sum of consecutive numbers from 1 - 6
		for (int i = 1; i <= 6; i++) {
			sum = sum + i;
		}

		System.out.println(sum);

//		sum = (6*(6+1))/2; => n = n(n+1)/2
//		System.out.println(sum);

		for (int i = 0; i <= a.length - 1; i++) {
			sum1 = sum1 + a[i];
		}
		System.out.println(sum1);

		int missingNumber = sum - sum1;
		System.out.println(missingNumber);
	}
}
