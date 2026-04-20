package CodingPrograms.StackPrograms;

import java.util.Stack;

public class CheckBalancedParanthesis {

	// Balanced mean -> All opening brackets should have it's corresponding close
	// bracket
	public static void main(String[] args) {

		String input = "{[()]}";

		System.out.println(checkParanthesis(input));

	}

	private static boolean checkParanthesis(String input) {
		Stack<Character> stack = new Stack<Character>();

		char[] inputArray = input.toCharArray();

		for (char c : inputArray) {

			if (c == '(' || c == '[' || c == '{')
				stack.push(c);
			else {
				if (c == ')' || c == ']' || c == '}') {
					if (stack.isEmpty())
						return false; // Mismatch occured, No opening bracket is present
					else {
						Character topChar = stack.pop();
						if ((topChar == '(' && c != ')') || (topChar == '[' && c != ']') || (topChar == '{' && c != '}'))
							return false;
					}
				}
			}

		}

		return stack.isEmpty();
	}

}
