package StringManipulation;

import java.util.HashMap;
import java.util.Map;

public class StringManipulation1 {

	public static void main(String[] args) {
		
		int a[]={10,20,20,30,10};

		Map<Integer,Integer> mp = new HashMap<Integer,Integer>();

		for(int i = 0;i<=a.length-1;i++){
		    if(mp.containsKey(a[i])){
			    mp.put(a[i],mp.get(a[i])+1);
			}
			else{
			mp.put(a[i],1);
			}

		}

		System.out.println(mp);
	}

}
