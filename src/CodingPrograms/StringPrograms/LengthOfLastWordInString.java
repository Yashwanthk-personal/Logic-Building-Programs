package CodingPrograms.StringPrograms;

public class LengthOfLastWordInString {

	public static void main(String[] args) {
		String s = "   Hello!    World   ";

		s = s.trim();
		int count = 0;
		char[] charArray = s.toCharArray();
		// ['H','e','l','l','o','!',' ',' ',' ',' ','W','o','r','l','d'];

		// Traverse from the end
		for (int i = charArray.length - 1; i >= 0; i--) {
			if (charArray[i] != ' ')
				count++;
			else if (count > 0) // optional, required -> if trim() is not used
				break;
		}

		System.out.println("The length of the last word of the string is: " + count);
	}
}
