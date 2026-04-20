package CodingPrograms.ArrayPrograms;

public class multipleDuplicatesInArray {

	public static void main(String[] args) {

		int[] a = { 10, 20, 40, 10, 20, 10, 10, 20, 30, 10 };
		int[] duplicates = new int[a.length];

		for (int i = 0; i < a.length; i++) {
			for (int j = i + 1; j < duplicates.length; j++) {
				if (a[i] == a[j])
					duplicates[j] = -1;
			}
		}

		for (int i = 0; i < duplicates.length; i++) {
			if (duplicates[i] == -1)
				System.out.println("Duplicate number: " + a[i] + " - found at index: " + i);
		}
	}

}