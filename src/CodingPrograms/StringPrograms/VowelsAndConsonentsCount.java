package CodingPrograms.StringPrograms;

public class VowelsAndConsonentsCount {

	public static void main(String[] args) {

		String str = "Automation Testing";

		int vowels = 0, consonents = 0;

		for (char ch : str.toLowerCase().toCharArray()) {
			if (ch >= 'a' && ch <= 'z') {
				if ("aeiou".indexOf(String.valueOf(ch)) != -1)
					vowels++;
				else
					consonents++;
			}
		}

		System.out.println("Vowels count: " + vowels);
		System.out.println("Consonents count: " + consonents);
	}

}
