package March_Practice;

import java.util.HashMap;
import java.util.Map;

public class CharacterFrequency {

	public static void main(String[] args) {
		 
        String str = "My name is Khan yours name";
        Map<Character,Integer> mp = new HashMap<Character,Integer>();
        
        char[] ch=str.toCharArray();
        //System.out.println(ch);
        for(char c:ch){
            if(mp.containsKey(c)){
              mp.put(c, mp.get(c)+1);
            }
            else{
            	mp.put(c, 1);
            }
        }
        System.out.println(mp);
	}

}
