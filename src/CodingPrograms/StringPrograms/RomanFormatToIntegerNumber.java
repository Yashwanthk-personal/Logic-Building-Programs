package CodingPrograms.StringPrograms;

import java.util.HashMap;
import java.util.Map;

public class RomanFormatToIntegerNumber {

	/**
	 * XII = 12 R -> L => Values are increasing - Addition
	 * 
	 * IX = 9 R -> L => Values are decreasing - Subtraction
	 * 
	 */
	public static void main(String[] args) {

		String romanInput = "XII";
		Map<Character, Integer> romanValues = new HashMap<Character, Integer>();
		romanValues.put('V', 5);
		romanValues.put('I', 1);
		romanValues.put('X', 10);
		
		int previousValue = 0;
		int result = 0;

		for (int i = romanInput.length() - 1; i >= 0; i--) {

			char current = romanInput.charAt(i);
		
			Integer currentValue = romanValues.get(current);

			if (currentValue >= previousValue)
				result = result + currentValue;
			else
				result = result - currentValue;

			previousValue = currentValue;
		}
		
		System.out.println(result);

	}

}
