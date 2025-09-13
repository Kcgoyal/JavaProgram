package RemoveSpecialCharacter;

public class RemoveSpecialCharacter {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		String str = "https://www.gaagle.com";
		
		String output = str.replace('a', 'o');
		
		System.out.println(output);
		
		String str1 = "India.Pakistan.SriLanka";
		
		
	
		
		String output1 = str1.replaceAll("[^a-zA-z0-9]", "\n");
		System.out.println(output1);

	}

}
