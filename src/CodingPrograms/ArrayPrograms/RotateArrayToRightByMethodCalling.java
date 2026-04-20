package CodingPrograms.ArrayPrograms;

public class RotateArrayToRightByMethodCalling {

	// Clock-wise Rotation
	public static void reverse(int[] arr, int start, int end) {
		while (start < end) {
			int temp = arr[start];
			arr[start] = arr[end];
			arr[end] = temp;
			
			start++;
			end--;
		}
	}

	public static void main(String[] args) {

		int[] arr = { 1, 2, 3, 4, 5 };
		int k = 2;
		
		int n = arr.length;

		// Fitting k value lies in between the lenght of array
		k = k % n; // important -> If K exceeds length of array... 

		// Right ROTATION
		reverse(arr, 0, n - 1); // Complete Reverse
		reverse(arr, k, n - 1); // Right End Part Reverse
		reverse(arr, 0, k - 1); // Left End Remaining Part Reverse

		for (int num : arr)
			System.out.print(num + " ");
	}

}
