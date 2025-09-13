package StringManipulation;

public class StringManipulation2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String input = "aabbcc";
		String str ="";
		StringBuffer str1 = new StringBuffer();
		for(int i=0;i<input.length();i++){
		     if(input.charAt(i)!=input.charAt(i)+1){
		             str=str+ input.charAt(i);
			 }
		     
		     str1.append(str);	 
			 System.out.println(str1);
			// System.out.println(str1);
		}
	}

}
