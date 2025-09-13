package ReverseString;

public class UsingBuilderandBuffer {

	public static void main(String[] args) {
             
		String str= "My name is Rahul";
		//Approach -3
		StringBuffer output = new StringBuffer(str);
		System.out.println(output.reverse());
		
		//Approach -4
		StringBuilder output1 = new StringBuilder(str);
		System.out.println(output1.reverse());
	}

}
