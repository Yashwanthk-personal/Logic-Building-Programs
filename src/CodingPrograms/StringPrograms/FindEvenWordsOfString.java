package CodingPrograms.StringPrograms;

public class FindEvenWordsOfString {

	// Words who's length is divisible by 2
	public static void main(String[] args) {

		String input = "The sky is blue and vast under the wood";
		int count = 0;

		String[] inputWords = input.split(" ");

		for (String string : inputWords) {
			if (((string.length() % 2) == 0)) {
				count++;
				System.out.println("Even words of the Strings are: " + string);
			}
		}

		System.out.println("Total Count of even words in String:" + count);
	}

}
