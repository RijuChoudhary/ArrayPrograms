package arrays;

import java.util.Arrays;

public class Arrayprogram2rev {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int array1[]=new int[4];
		array1[0]=74;
		array1[1]=12;
		array1[2]=25;
		array1[3]=79;
		
		int array2[]=new int[array1.length];
		array2[3]=array1[0];
		array2[2]=array1[1];
		array2[1]=array1[2];
		array2[0]=array1[3];
		for(int i=0,j=array1.length-1;i<array1.length;i++,j--) {
			array2[j]=array1[i];
		}
		System.out.println(Arrays.toString(array1));
		System.out.println(Arrays.toString(array2));
		
	}
}


