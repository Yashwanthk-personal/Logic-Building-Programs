package CodingPrograms.StringPrograms;

public class CheckStringContainsOnlyAlphabets {

	public static void main(String[] args) {
		
		String input = "Automation Testing";
		
		if(input.matches("[a-zA-Z\\s]+"))
			System.out.println("String contains only alphabets");
		else
			System.out.println("String does not contains only alphabets");

	}

}
