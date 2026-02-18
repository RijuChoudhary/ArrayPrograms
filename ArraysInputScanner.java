package arrays;

import java.util.Arrays;
import java.util.Scanner;

public class ArraysInputScanner {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Scanner s1=new Scanner(System.in);
		System.out.println("enter size of array");
		int rollno[]=new int[s1.nextInt()];
		
		
		//rollno[0]=s1.nextInt();
		//rollno[1]=s1.nextInt();
		//rollno[2]=s1.nextInt();
		//2System.out.println(Arrays.toString(rollno));
		for(int i=0;i<rollno.length;i++) {
			rollno[i]=s1.nextInt();
			
		}
		System.out.println(Arrays.toString(rollno));
				
		

	}

}
