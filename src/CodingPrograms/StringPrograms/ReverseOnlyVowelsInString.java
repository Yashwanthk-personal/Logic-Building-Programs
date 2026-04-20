package CodingPrograms.StringPrograms;

public class ReverseOnlyVowelsInString {

	public static void main(String[] args) {

		String input = "Nivedtha";
		String vowels = "aeiouAEIOU";

		char[] inputArray = input.toCharArray();

		int left = 0;
		int right = inputArray.length - 1;

		while (left < right) {
			
			if (vowels.indexOf(inputArray[left]) == -1)
				left++;
			else if (vowels.indexOf(inputArray[right]) == -1)
				right--;
			else {
				char temp = inputArray[left];
				inputArray[left] = inputArray[right];
				inputArray[right] = temp;
				left++;
				right--;
				System.out.println(inputArray);
			}
			
		}

		System.out.println(inputArray);

	}

}
