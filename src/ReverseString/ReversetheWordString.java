package ReverseString;

public class ReversetheWordString {

	public static void main(String[] args) {
			
		  String str = "My name is Khan";
		  
		  String[] words = str.split(" ");
		  System.out.println(words);
		  System.out.println(words.length);
		  String reverse = "";
		  for(String word : words) {
			  System.out.println(word);
			  for(int i = word.length()-1 ; i>=0;i--) {
				   reverse= reverse+word.charAt(i);
			  }
			 // System.out.println(word);
		  }
		  System.out.println(reverse);
	}

}
