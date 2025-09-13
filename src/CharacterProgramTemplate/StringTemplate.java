package CharacterProgramTemplate;

public class StringTemplate {

	public static void main(String[] args) {
		  String str = "A Red seed";
	        //int count=0;
	        String w="";
	        String str1=str+" ";
	        
	        for(int i=0;i<str1.length();i++){
	           char c = str1.charAt(i);
	          if(c != ' '){
	              w=w+c;
	          }
	          else{
	        	  char f=w.charAt(0);
	        	  char l =w.charAt(w.length()-1);
	        	  String m = w.substring(1, w.length()-1);
	        	  
	        	  //str1=str1+l+m+f+" ";
	        	 //System.out.println(f);
	        	 // System.out.println(m);
	        	  
	        	
	        	//  System.out.println(v);
					/*
					 * if(w.length()==3){ System.out.print(w); }
					 */
	              w="";
	          }
	        
	        }
	       // System.out.println(str1);

	}

}
