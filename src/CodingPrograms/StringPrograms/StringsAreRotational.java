package CodingPrograms.StringPrograms;

public class StringsAreRotational {

	public static void main(String[] args) {

		String s1 = "ABCD";
		String s2 = "CDAB";

		usingContainsMethod(s1, s2);

		System.out.println(withoutUsingContainsMethod(s1, s2));

	}

	private static boolean withoutUsingContainsMethod(String s1, String s2) {

		if (s1.length() != s2.length())
	        return false;

	    String temp = s1 + s1;

	    for (int i = 0; i <= temp.length() - s2.length(); i++) {

	        int j;
	        for (j = 0; j < s2.length(); j++) {
	            if (temp.charAt(i + j) != s2.charAt(j))
	                break;
	        }

	        if (j == s2.length())
	            return true;
	    }

	    return false;
	}

	public static void usingContainsMethod(String s1, String s2) {

		if (s1.length() == s2.length() && (s1 + s1).contains(s2)) {
			System.out.println("s2 is rotation of s1");
		} else {
			System.out.println("Not a rotation");
		}
	}

}
