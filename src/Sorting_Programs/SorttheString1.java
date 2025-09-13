package Sorting_Programs;

public class SorttheString1 {

	public static void main(String[] args) {

		//remove the space and sort the String
		String str = " your name is rahul ";
		
		//String str1 = str.replaceAll("\\s", "");
		//System.out.println(str1);
		char ch[] =str.toCharArray();
		char temp;
		for(int i = 0;i<ch.length;i++) {
			for(int j=i+1;j<ch.length;j++) {
				if(ch[i]>ch[j]) {
					temp=ch[i];
					ch[i]=ch[j];
					ch[j]=temp;
				}
			}
		}
		System.out.println(new String(ch));
		
	}

}
