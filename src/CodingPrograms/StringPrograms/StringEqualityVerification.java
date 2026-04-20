package CodingPrograms.StringPrograms;

public class StringEqualityVerification {

	public static void main(String[] args) {

		String str1 = "HELLO";
		String str2 = "hello";
		boolean isEqual = verifyStringEquality(str1, str2);
		System.out.println(isEqual);
	}

	public static boolean verifyStringEquality(String str1, String str2) {
		int str1Length = str1.length();
		int str2Length = str2.length();

		if (str1Length != str2Length)
			return false;

		for (int i = 0; i < str1Length; i++) {
			if (str1.toLowerCase().charAt(i) != str2.toLowerCase().charAt(i))
				return false;
		}

		return true;
	}

}
