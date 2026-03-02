package Assignment3;

import java.util.Arrays;

public class ConcatArray {

	public static void main(String[] args) {
		int[] a1= {1,2,3,4,5};
		int[] a2= {6,7,8,9};
		
		int lengtha1=a1.length;
		int lengtha2=a2.length;
		
		int[] result=new int[lengtha1 + lengtha2];
		
		System.arraycopy(a1,0,result,0,lengtha1);
		System.arraycopy(a2, 0, result, lengtha1, lengtha2);
		
		System.out.println(Arrays.toString(result));
		
		
	}

}
