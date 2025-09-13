package JavaAPI_ArrayList;

import java.util.ArrayList;

public class JavaAPI_ArrayList {

	public static void main(String[] args) {
			
		   //get the String which starts with a character
		
		ArrayList<String> ar = new ArrayList<String>();
		
		ar.add("Mohan");
		ar.add("Aarav");
		ar.add("arthav");
		ar.add("Karan");
		
		for(int i =0;i<ar.size();i++) {
			String output=ar.get(i);
			
			if(output.startsWith("A")) {
				System.out.println(output);
			}
			
			if(output.endsWith("v")) {
				System.out.println(output);
			}
			
		}
		
	}

}
