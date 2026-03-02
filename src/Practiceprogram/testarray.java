package Practiceprogram;

import java.util.Arrays;

public class testarray {

	public static void main(String[] args) {
/*
		int[][]a=new int[2][];
int [][]b= {{1,2,3},
		    {4,5}};

for(int i=0;i<b.length;i++)
{
	for(int j=0;j<b[i].length;j++)
	{
		System.out.print(b[i][j] +"  ");
	}
    System.out.println();
    
}*/

int[]a1= {1,2,3};
int[]a2= {4,5,6};
int la1=a1.length;
int la2=a2.length;

int[] result= new int[a1.length+a2.length];
System.arraycopy(a1,0,result,0,la1);
System.arraycopy(a2,0,result,la2,la1);
System.out.println(Arrays.toString(result));

		
}
}