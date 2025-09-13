package Collection;

import java.util.ArrayList;

public class Collection_ArrayList {

	public static void main(String[] args) {
			
		ArrayList<String>  al = new ArrayList<String>();
		al.add("hello");
		al.add("Mohan");
		//al.remove("Mohan");
		al.add("Rahul");
		al.add("null");
		al.add("Rahul");
		al.add("Rahul");
		
		
		System.out.println(al.get(2));
		System.out.println(al);
		//add,remove,contains,get method
		if(al.contains("hello")) {
			System.out.println("true");
		}
		
		System.out.println(al);
	}

	

}
