package CodingPrograms;

/**
 * 1 
 * 12 
 * 1 3 
 * 1  4 
 * 12345 
 * So this should be decided in inside for loop 
 * When j=1, you must print the value [Start column Element] 
 * When j=row, you must print the value [End Column Element] 
 * When row = totalNumberofLines, you must print the value [Botton Row]
 */
public class PatternProgramNumericHallowPyramid {

	public static void main(String[] args) {

		int totalLines = 10;
		
		for (int row = 1; row <= totalLines; row++) {
			for (int column = 1; column <= row; column++) {
				 
				if (column == 1 || column == row || row == totalLines)
					System.out.print(column);
				else
					System.out.print(" ");
			}
			
			System.out.println();
		}

	}

}
