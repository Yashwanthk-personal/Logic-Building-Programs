package CodingPrograms.StringPrograms;

public class ReplaceCharacterInString {

	public static void main(String[] args) {

		String name = "Yashwanth";
		String modifiedName = replaceChar(name, 'h', 'u');
		System.out.println(modifiedName);
	}

	private static String replaceChar(String name, char actualChar, char newChar) {

		char[] charArray = name.toCharArray();

		for (int i = 0; i < charArray.length; i++) {

			if (charArray[i] == actualChar) {
				charArray[i] = newChar;
			}
		}

		return new String(charArray);
	}

}
