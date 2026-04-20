package CodingPrograms.StringPrograms;

public class ReverseWordsInStringWithoutReversingString {

	public static void main(String[] args) {
		String str = "Test Automation Testing";

		// Call the method to reverse each word
		String result = reverseEachWord(str);

		// Print the result
		System.out.println("Result: " + result);
	}

	public static String reverseEachWord(String str) {
		// Split the string into words
		String[] words = str.split(" ");

		// StringBuilder to store the final result
		StringBuilder result = new StringBuilder();

		// Reverse each word manually
		for (String word : words) {
			String reversedWord = reverseWord(word);
			result.append(reversedWord).append(" "); // Append reversed word with a space
		}

		// Remove the trailing space and return
		return result.toString().trim();
	}

	public static String reverseWord(String word) {
		char[] chars = word.toCharArray();
		int start = 0;
		int end = chars.length - 1;

		// Reverse the characters in the word manually
		while (start < end) {
			char temp = chars[start];
			chars[start] = chars[end];
			chars[end] = temp;
			
			start++;
			end--;
		}

		return new String(chars);
	}

}
