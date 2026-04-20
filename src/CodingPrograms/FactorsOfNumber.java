package CodingPrograms;

public class FactorsOfNumber {

	// Number which divides the given number completely - Factors
	public static void main(String[] args) {

		int number = 34;
		int i = 1;

		while (i <= number) {

			if (number % i == 0)
				System.out.println(i);

			i++;

		}

	}

}
