package CodingPrograms.CollectionsPrograms;

import java.util.ArrayList;

public class PrintEvenOrOddFromArrayList {

	public static void main(String[] args) {

		ArrayList al = new ArrayList();
		al.add("Java");
		al.add(24);
		al.add(34.5);
		al.add(null);
		al.add(null);
		al.add(13);

		for (Object obj : al) {
			
			if (obj instanceof Integer) {	
				// Converting Object Type to Integer Type
				Integer objInInteger = (Integer) obj;
				
				// Converting Integer Type to int type
				int objInInt = objInInteger.intValue();

				// Finding Modulus, this required data in int type
				if (objInInt % 2 == 0) {
					System.out.println("Even is: " + objInInt);
				} else 
					System.out.println("Odd is: " + objInInt);
			}
		}

	}

}
