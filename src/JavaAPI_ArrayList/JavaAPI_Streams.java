package JavaAPI_ArrayList;

import java.util.ArrayList;

public class JavaAPI_Streams {

	public static void main(String[] args) {
		
		ArrayList<String> ar = new ArrayList<String>();
		
		ar.add("Mohan");
		ar.add("Aarav");
		ar.add("Krthav");
		ar.add("Karan");
		
		Long l =ar.stream().filter(s->s.startsWith("K")).count();
		//Long l = ar.stream().filter(s->s.contains("A")).count();
		
		System.out.println(l);
	}

}
