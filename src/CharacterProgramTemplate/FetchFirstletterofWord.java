package CharacterProgramTemplate;

public class FetchFirstletterofWord {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		String str = "My name is RED ";
		String w="";
		String ns ="";
		for(int i=0;i<=str.length()-1;i++) {
			
			char c=str.charAt(i);
			
			if(c!=' ') {
				w=w+c;
			}
			else
			{
				//System.out.println(w.charAt(0));
				// - First Two Characters of a Word
				//System.out.println(w.substring(0,2);
				
				// Only the Words Starting with R in a Sentence
				// if(w.startsWith("R"))
				//System.out.println(w);
				
				//Change from red to Blue in a Sentence
				if(w.equals("RED"))
					ns=ns+"BLUE"+" ";
				else
					ns = ns+w+" ";
				
				w="";
			}
		}
		System.out.println(ns);

	}

}
