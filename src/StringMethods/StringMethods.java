package StringMethods;

public class StringMethods {

	public static void main(String[] args) {
			
		String str = "This is a String";
		//To find indexOf of the Character or String
		int n =str.indexOf("St");
		
		System.out.println(n);
		//To find indexOf of the Character or String 
		//parameter -char or String and formindex searching
		int n1 = str.indexOf("ri", 8);
		System.out.println(n1);
		
		int n2 = str.lastIndexOf('S');
		System.out.println(n2);
		
		//char ch1[] = str.toCharArray();
		
		
		//returns the string from beginning index
		String s2  =str.substring(3);
		
		System.out.println(s2);
		//returns the values from the beginning Index to end Index
		String s3 =str.substring(4, 8);
		System.out.println(s3);
	}

}
