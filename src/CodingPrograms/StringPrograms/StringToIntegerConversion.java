package CodingPrograms.StringPrograms;

public class StringToIntegerConversion {

	/**
	 * // The character '0' has an ASCII value of 48. Similarly, '1' has an ASCII
	 * value of 49, '2' is 50, and so on up to '9', which is 57. 1=> (49-48) = 1,
	 * 2=> (50-48) = 2, 3=> (51-48) = 3....
	 */
	public static void main(String[] args) {

		String str = "123456";

		int resultInt = 0;

		for (char ch : str.toCharArray()) {

			resultInt = resultInt * 10 + (ch - '0');

		}

		System.out.println("Converted Integer: " + resultInt);
	}

}
