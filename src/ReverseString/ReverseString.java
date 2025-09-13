package ReverseString;

public class ReverseString {

	//Using toCharArray() Method
	//Using charAt(int index) Method
	//Using StringBuffer Method
	//Using StringBuilder Method
	public static void main(String[] args) {
		//Approach -1	
		String str = "My name is goyal";
		String output="";
		for(int i = str.length()-1;i>=0;i--) {
			output =output + str.charAt(i);
		}
		System.out.println(output);
		
	}

}
