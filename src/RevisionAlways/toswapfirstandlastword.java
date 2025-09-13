package RevisionAlways;

public class toswapfirstandlastword {

	public static void main(String[] args) {
			
		String sentence = "This is a great person MohanSingh";
		//Arrays of String
		String words[]=sentence.split("\\s");
		//Logic Swapping the Words
		if(words.length>1) {
			String temp = words[0];
			words[0]=words[words.length-1];
			words[words.length-1]=temp;
		}
		//Joined the words after the Swapping
		String swapped = String.join(" ", words);
		
		System.out.println(sentence);
		System.out.println(swapped);

	}

}
