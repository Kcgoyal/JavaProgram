package CharacterProgramTemplate;

public class Character {

	public static void main(String[] args) {
	 
		int[] arr = {34,54,3,2,67,89};
		
		int max=arr[0];
		int secondmax =arr[0];
		
		for(int i=0;i<arr.length;i++) {
			
			if(arr[i]>max) {
				max=arr[i];
			}
		}
		for(int i=0;i<arr.length;i++) {
			 if(arr[i]>secondmax && arr[i]!=max) {
				 secondmax=arr[i];
			}
			
		}
		
		System.out.println(max);
		System.out.println(secondmax);
		
	
		}	
	    
	}








