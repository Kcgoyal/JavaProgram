package Collection;

import java.util.HashSet;
import java.util.Iterator;

public class Collection_HashSet {

	public static void main(String[] args) {
			
		HashSet<String> hs = new HashSet<String>();
		
		hs.add("Mohan");
		hs.add("Rahul");
		hs.add("Pavan");
		hs.add("Mohan");
		hs.add("Mohan");
		
		//System.out.println(hs);
		//to iterate the elements
		Iterator<String> it=hs.iterator();
		while(it.hasNext()) {
          System.out.println(it.next());
		}
		//System.out.println(hs);
		
	}

}
