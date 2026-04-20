package CodingPrograms;

public class CheckPrimeNumber {

	public static void main(String[] args) {

		int number = 20;
		boolean isPrimeNumber = false;

		for (int i = 2; i < number / 2; i++) {

			if (number % i == 0) {
				isPrimeNumber = false;
				break;
			} else
				isPrimeNumber = true;

		}

		if (isPrimeNumber)
			System.out.println("The given number is Prime Number: " + number);
		else
			System.out.println("The given number is not a Prime Number: " + number);
	}

}
