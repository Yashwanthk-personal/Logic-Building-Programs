package CodingPrograms;

public class MultiplesOfNumber {

	public static void main(String[] args) {

		int number = 4;
		int multiples = 10;
		int count = 1, prod = 1;

		while (count <= multiples) {
			prod = number * count;
			System.out.println(prod);

			count++;
		}

	}

}
