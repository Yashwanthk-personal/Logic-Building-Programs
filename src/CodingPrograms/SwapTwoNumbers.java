package CodingPrograms;

public class SwapTwoNumbers {

	public static void main(String[] args) {
		int a = 23; // 10111
		int b = 74; // 1001010

		System.out.println("Before Swap Numbers: a = " + a + ", and b = " + b + ".\n");

//		String swappedNumber1 = swapTwoNumbersWithTemp(a, b);
//		System.out.println(swappedNumber1);

//		String swappedNumber2 = swapTwoNumbersWithoutTemp(a, b);
//		System.out.println(swappedNumber2);

		String swappedNumber3 = swapTwoNumbersUsingBitwiseOperator(a, b);
		System.out.println(swappedNumber3);

	}

	// Memory optimization is required boz of temp
	private static String swapTwoNumbersWithTemp(int a, int b) {
		System.out.println("Using temp variable");
		int temp = a;
		a = b;
		b = temp;		
		return "Numbers After Swapping: a = " + a + ", and b = " + b + ".\n";
	}

	// Optimized way to swap 2 numbers
	private static String swapTwoNumbersWithoutTemp(int a, int b) {
		System.out.println("Using mathematical operator");
		a = a + b; // 70
		b = a - b; // 70 - 60
		a = a - b; // 70 - 10
		return "Numbers After Swapping: a = " + a + ", and b = " + b + ".\n";
	}

	// Most efficient solution
	private static String swapTwoNumbersUsingBitwiseOperator(int a, int b) {
		// This operators compares the number after converting it to Binary format
		// Using EX-OR Operator => Return 0 if the 2 binary are same or else 1
		System.out.println("Using Logical/Bitwise operator");

		a = a ^ b;
		b = a ^ b;
		a = a ^ b;

		return "Numbers After Swapping: a = " + a + ", and b = " + b + ".\n";
	}
}
