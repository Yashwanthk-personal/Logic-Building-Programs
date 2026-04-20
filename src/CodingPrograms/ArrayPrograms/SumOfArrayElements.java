package CodingPrograms.ArrayPrograms;

public class SumOfArrayElements {

	public static void main(String[] args) {

		int number[] = {1,22,45,67,89};
		long sum = 0;
		long sum1 = 0;

		for (int i = 0; i < number.length; i++) {
			sum = sum + number[i];
		}
		
		for (int i : number) {
			sum1 = sum1 + i;
		}
		
		System.out.println(sum);
		System.out.println(sum1);

	}

}
