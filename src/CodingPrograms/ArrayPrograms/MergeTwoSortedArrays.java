package CodingPrograms.ArrayPrograms;

import java.util.Arrays;

public class MergeTwoSortedArrays {

	public static void main(String[] args) {

		int[] a1 = { 1, 2, 4 };
		int p1 = 0;

		int[] a2 = { 3, 5 };
		int p2 = 0;

		int[] a3 = new int[a1.length + a2.length];
		int p3 = 0;

		while (p1 < a1.length && p2 < a2.length) {

			if (a1[p1] < a2[p2]) {
				a3[p3] = a1[p1];
				p3++;
				p1++;
			} else {
				a3[p3] = a2[p2];
				p3++;
				p2++;
			}
		}

		// If anyone of the arrays elements left out due to lenght excess
		while (p1 < a1.length) {
			a3[p3] = a1[p1];
			p3++;
			p1++;
		}

		while (p2 < a2.length) {
			a3[p3] = a2[p2];
			p3++;
			p2++;
		}

		
		System.out.println(Arrays.toString(a1));
		System.out.println(Arrays.toString(a2));
		System.out.println(Arrays.toString(a3));
	}

}
