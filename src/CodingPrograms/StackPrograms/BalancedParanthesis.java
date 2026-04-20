package CodingPrograms.StackPrograms;

import java.util.Stack;

public class BalancedParanthesis {

	public static void main(String[] args) {

		String input = "The quick (brown [fox] jumps {over} the lazy dog)";

		if (areBracketsBalanced(input)) {
			System.out.println("The given string has balanced brackets.");
		} else {
			System.out.println("The given string does not have balanced brackets.");
		}
	}

	public static boolean areBracketsBalanced(String str) {
		Stack<Character> stack = new Stack<>();

		for (char ch : str.toCharArray()) {

			// Push opening brackets onto the stack
			if (ch == '(' || ch == '[' || ch == '{') {
				stack.push(ch); // ( [
			}

			// Check for matching closing brackets
			else if (ch == ')' || ch == ']' || ch == '}') {
				if (stack.isEmpty())
					return false; // No opening bracket to match

				char top = stack.pop();
				return isMatchingPair(top, ch); // Mismatched brackets
			}
		}

		return stack.isEmpty(); // True if no unmatched opening brackets
	}

	private static boolean isMatchingPair(char open, char close) {
		return (open == '(' && close == ')') || (open == '[' && close == ']') || (open == '{' && close == '}');
	}

}
