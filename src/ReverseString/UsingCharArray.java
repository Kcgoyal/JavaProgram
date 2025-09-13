package ReverseString;

public class UsingCharArray {

	public static void main(String[] args) {
		 
		String str = "How are you";
		
		char[] output = str.toCharArray();
		
		for(int i=output.length-1;i>=0;i--) {
			System.out.print(output[i]);
		}
	}

}
