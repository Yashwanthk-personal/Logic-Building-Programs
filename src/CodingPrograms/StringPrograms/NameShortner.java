package CodingPrograms.StringPrograms;

public class NameShortner {

	// M. K. Yashwanth
	public static void main(String[] args) {
		StringBuilder sb = null;
		String input = "Madavadi Krishna";

		String[] inputArray = input.split(" ");
		
		if (inputArray.length < 2)
			System.out.println(input);
		else {
			sb = new StringBuilder();

			for (int i = 0; i < inputArray.length - 1; i++) {

				sb.append(inputArray[i].charAt(0));
				sb.append(". ");
			}

			sb.append(inputArray[inputArray.length - 1]);
		}

		System.out.println(sb);

	}

}
