package CodingPrograms;

public class PatternProgram1 {

	/**
	 * 1
	 * 12
	 * 123
	 * 1234
	 * 12345 -> 5 Rows & 5 Columns
	 * System.out.print((char)(64 + j)); -> To print the Alphabets
	 */
	public static void main(String[] args) {

		int totalNumberOfLines = 5;

		for (int row = 1; row <= totalNumberOfLines; row++) {
			char ch = 'A';

			for (int j = 1; j <= row ; j++) {
				System.out.print(ch++);
			}
			
			System.out.println();
		}

	}

}
