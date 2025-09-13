package Collections_Programs;

import java.util.ArrayList;
import java.util.Iterator;

public class Demo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ArrayList al = new ArrayList();
		
		al.add(35);
		al.add("Welcome");
		
		Iterator x=al.iterator();
		
		while(x.hasNext()) {
			Object n=x.next();
			System.out.println(n);
		}
		//System.out.println(al);
		
		
		

	}

}
