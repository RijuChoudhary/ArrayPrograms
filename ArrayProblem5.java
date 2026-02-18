package arrays;

import java.util.List;

public class ArrayProblem5 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		double input[]=new double[4];
		input[0]=14;
		input[1]=16;
		input[2]=19;
		input[3]=10;
		double sum=0;
		for(int i=0;i<input.length;i++) {
			sum=sum+input[i];
		}
		
		double avg=sum/input.length;
		System.out.println(avg);
		

	}

}
