package CodingPrograms.StringPrograms;

public class ReversingSentence {

	public static void main(String[] args) {

		String sentence = "Hello, World! My Name is Yashwanth";

		String reversedWords = reversedWordsSentence(sentence);
		System.out.println(reversedWords);
	}

	private static String reversedWordsSentence(String sentence) {
		String[] words = sentence.split("\\s+");

		StringBuffer reversedString = new StringBuffer();

		for (int i = words.length - 1; i >= 0; i--) {
			reversedString.append(words[i]).append(" ");
		}

		return reversedString.toString().trim();
	}
}
