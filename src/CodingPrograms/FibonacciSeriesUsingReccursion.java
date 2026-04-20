package CodingPrograms;

public class FibonacciSeriesUsingReccursion {

	// Using recurrsion
	public static void main(String[] args) {

		System.out.println("Fibonacci Series!!!");
		int n = 10;

		for (int i = 0; i < n; i++) {
			System.out.print(findFibonacciSeries(i) + " ");
		}

	}

	private static int findFibonacciSeries(int n) {
		if (n <= 1)
			return n;
		
		return findFibonacciSeries(n - 1) + findFibonacciSeries(n - 2);
	}

}
