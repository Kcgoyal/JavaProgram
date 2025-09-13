package Arrays_Programs;

import java.util.Scanner;

public class sortingthearray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		//Declare the array
		int[] a = new int[]{10,20,15,5,8,67,45,23};
		
		//Get the values from keyword
		//Scanner sc  = new Scanner(System.in);
		//int b = sc.nextInt();
		int temp=0;
		for(int i=0;i<a.length;i++) {
			 for(int j=i+1;j<a.length;j++) {
				 if(a[i]>a[j]) {
					 temp = a[i];
					 a[i]=a[j];
					 a[j]=temp;
				 }
				//System.out.println(a[i]);
			 }
			System.out.println(a[i]);
		}

	}

}
