package CodingPrograms.StringPrograms;

public class LengthOfStringWithoutInbuiltMethod {

	public static void main(String[] args) {
		
		String input = "Yashwanth";
		char[] charArray = input.toCharArray();
		int length = 0;
		
		for (char ch : charArray) {
			length++;
		}
		
		
		System.out.println("Length of the String is: "+length);
	}
	
}
