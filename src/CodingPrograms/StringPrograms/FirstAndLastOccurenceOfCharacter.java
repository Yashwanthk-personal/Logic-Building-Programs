package CodingPrograms.StringPrograms;

public class FirstAndLastOccurenceOfCharacter {

	public static void main(String[] args) {

		int firstIndex = -1;
		int lastIndex = -1;

		String input = "Hello World!";

		for (int index = 0; index <= input.length() - 1; index++) {
			if (input.charAt(index) == 'o' || input.charAt(index) == 'O') {
				firstIndex = index;
				break;
			}
		}
		
		for (int index = (input.length()-1); index >= firstIndex; index--) {
			if (input.charAt(index) == 'o' || input.charAt(index) == 'O') {
				lastIndex = index;
				break;
			}
		}
		
		System.out.println("First occurance found at: "+ firstIndex);
		System.out.println("Last occurance found at: "+ lastIndex);


	}

}
