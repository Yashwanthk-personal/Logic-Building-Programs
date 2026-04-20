package CodingPrograms.StringPrograms;

public class CheckStringIsPangram {

	/**
	 * The quick brown fox jumps over the lazy dog -> Pangram String [Contains all
	 * 26 alphabets] Checks for the Pangram String Case insensitive search - keep it
	 * lowercase Lenght of String >= 26 Traverse and check for all the alphabets in
	 * string [indexOf('char')-> returns 1 if exists or else -1] if -1 returns, then
	 * this string is not a pangram.
	 */
	public static void main(String[] args) {
		String input = "The quick brown fox jumps over the lazy dog";

		boolean result = checkForPangram(input);
		System.out.println("The input string is pangram?? -> " + result);
	}

	public static boolean checkForPangram(String input) {
		boolean isPangram = false;
		char[] alphabets = { 'a', 'b', 'c', 'd', 'e', 'f', 'g', 'h', 'i', 'j', 'k', 'l', 'm', 'n', 'o', 'p', 'q', 'r',
				's', 't', 'u', 'v', 'w', 'x', 'y', 'z' };

		String inputInLowerCase = input.toLowerCase();

		if (inputInLowerCase.length() >= 26) {

			// for (char i ='a' ; i<= 'z' ; i++)
			for (int i = 0; i < alphabets.length; i++) {

				System.out.println(alphabets[i] + "->" + inputInLowerCase.indexOf(alphabets[i]));
				if (inputInLowerCase.indexOf(alphabets[i]) == -1)
					return false;
				else
					isPangram = true;
			}

		} else {
			System.out.println("The given input is not a Pangram");
			return false;
		}

		return isPangram;
	}

}
