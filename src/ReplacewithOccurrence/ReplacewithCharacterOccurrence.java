package ReplacewithOccurrence;

public class ReplacewithCharacterOccurrence {

	public static void main(String[] args) {
		//Declare the String	
		String str = "MahakalText";
		//Declare the char to replace with
		char replaceChar ='a';
		
		//Convert to Character Array
		char[] charray = str.toCharArray();
		System.out.println(charray.length);
		//Count the occurrence of Character in the String
		int count= 1;
		for(int i = 0;i<charray.length;i++ ) {
			//Convert to the String to  specific char
			char ch =str.charAt(i);
			if(ch==replaceChar) {
			//Count the Character with count of Occurrence
			str =	str.replaceFirst(String.valueOf(ch), String.valueOf(count));
				count++;
			}
		}
		
		System.out.println(str);
		
		
		
	}

}
