package CodingPrograms.StringPrograms;

public class IntegerNumberToRomanFormat {

	/**
	 * L X V I [50, 10, 5, 1] Given number check where is stands, then subtract with
	 * near value, take remainder -> repeate this
	 */
	public static void main(String[] args) {
		int num = 55;
		String[] symbols = { "L", "X", "V", "I" };
		int[] values = { 50, 10, 5, 1 };
		StringBuilder sb = new StringBuilder();

		for (int i = 0; i <= values.length - 1; i++) {
			while (num >= values[i]) {
				num = num - values[i];
				sb.append(symbols[i]);
			}
		}

		System.out.println(sb.toString());
	}

}
