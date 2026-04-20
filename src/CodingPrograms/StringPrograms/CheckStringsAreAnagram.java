package CodingPrograms.StringPrograms;

import java.util.Arrays;

public class CheckStringsAreAnagram {

	/**
	 * Two String are having same characters [silent <-> listen]
	 */
	public static void main(String[] args) {

		String s1 = "Silent";
		String s2 = "Listen";

		if (s1.length() == s2.length()) {
			char[] s1Array = (s1.toLowerCase()).toCharArray();
			char[] s2Array = (s2.toLowerCase()).toCharArray();

			Arrays.sort(s1Array);
			Arrays.sort(s2Array);

			boolean result = Arrays.equals(s1Array, s2Array);
			System.out.println(result);

		} else {
			System.out.println("No");
		}

	}

}
