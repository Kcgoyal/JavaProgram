package StringMethods;

public class WordManipulation {

	public static void main(String[] args) {
			
		String s  = "This is a String";
		//s+="";
		
		String word = "", lword = "";
		
		int end = 0 , position = 0,l=0;
		
		
		while(s.indexOf(' ', position)>0) {
			//find the postion of word end
			end= s.indexOf(' ', position);
			//System.out.println(end);
			//return the word
			word = s.substring(position, end);
			//System.out.println(word);
			//add the +1 to find the next word
			
			//System.out.println(position);
			
			if(word.length()>l) {
				l = word.length();
				lword = word;
			}
			position = end + 1;
		}
		System.out.println("word ="+ lword+ "len ="+l);
	}

}
