package CodingPrograms;

import java.util.Scanner;

// 153 = Sum of Cube of each digits should be equal to 153
public class ArmstrongNumber {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		System.out.println("Provide the number to check for Armstrong");
		int number = sc.nextInt();

		int copyNumber = number;
		int armStrongNumber = 0;

		int lastDigit;

		while (copyNumber != 0) {
			lastDigit = copyNumber % 10;
			armStrongNumber = armStrongNumber + (lastDigit * lastDigit * lastDigit);
			copyNumber = copyNumber / 10;
		}

		if (armStrongNumber == number)
			System.out.println("The given number: " + number + " is an Arm Strong Number");
		else
			System.out.println("The given number: " + number + " is not an Arm Strong Number");

	}

}
