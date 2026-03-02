package day9;

public class Array2D {

	public static void main(String[] args) {
		int[][]a=new int[2][];
	
		int[][]b= {{10,20,30},
				{40,50,60},
				{70,80}};
				
		
		for(int i=0;i<b.length;i++)
		{
			for (int j=0;j<b[i].length;j++)
			{
				System.out.print(b[i][j]+ " ");
				
			}
			System.out.println();
		}
		
	}

}
