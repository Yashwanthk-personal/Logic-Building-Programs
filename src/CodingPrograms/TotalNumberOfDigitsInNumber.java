package CodingPrograms;

public class TotalNumberOfDigitsInNumber {

	public static void main(String[] args) {

		int number = 123445;
		int count = 0;

		while (number != 0) {
			number = number / 10;
			count++;
		}

		System.out.println("Total number of digits: " + count);
	}

}
