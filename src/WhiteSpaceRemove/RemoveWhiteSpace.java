package WhiteSpaceRemove;

public class RemoveWhiteSpace {

	public static void main(String[] args) {
				
		String str =" j a v a A P I ";
		String output1 = str.trim();
		System.out.println(output1);
		
		String output2=str.replaceAll("\\s", "");
		System.out.println(output2);
	}

}
