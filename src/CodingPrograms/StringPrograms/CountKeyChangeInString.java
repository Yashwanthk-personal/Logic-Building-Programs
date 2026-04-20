package CodingPrograms.StringPrograms;

public class CountKeyChangeInString {

	/**
	 * -> "abcdBc" - a -> b -> c -> d - 3 key changes [Cases insensitive]
	 */
	public static void main(String[] args) {

		String input = "Yas h w a n th";
		int count = 0;

		char lastKey = input.toCharArray()[0];
		lastKey = Character.toLowerCase(lastKey);

		for (int i = 1; i < input.length() - 1; i++) {

			char currentKey = input.toCharArray()[i];
			currentKey = Character.toLowerCase(currentKey);

			if (currentKey != ' ' && currentKey != lastKey) {
				count++;
				lastKey = currentKey;
			}
		}

		System.out.println("Total number of keys changes is: " + count);
	}

}
