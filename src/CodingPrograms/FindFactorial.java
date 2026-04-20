package CodingPrograms;

import java.math.BigInteger;

public class FindFactorial {

	public static void main(String[] args) {
		int number = 5;
		int result = 1;
		int finalResult = factorialOfSmallNumber(number, result);
		System.out.println("Factorial of the small number " + number + " is: " + finalResult);

		int bigNumber = 23;
		BigInteger result1 = BigInteger.ONE;
		BigInteger finalResult1 = factorialOfBigNumber(bigNumber, result1);
		System.out.println("Factorial of the small number " + bigNumber + " is: " + finalResult1);

	}

	private static int factorialOfSmallNumber(int number, int result) {

		for (int i = 1; i <= number; i++) {
			result = result * i;
		}

		return result;
	}

	private static BigInteger factorialOfBigNumber(int number, BigInteger result1) {

		for (int i = 1; i <= number; i++) {
			result1 = result1.multiply(BigInteger.valueOf(i));
		}

		return result1;
	}

}
