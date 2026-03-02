package Practiceprogram;

public class bublesort {

	public static void main(String[] args) {
		int [] a= {7,2,1,3,6};
		
		for(int i=0;i<a.length-1;i++)
		{
			for(int j=0;j<a.length-1-i;j++)
			{
				if(a[j] > a[j+1]) {
					
					int temp=a[j];
					a[j]=a[j+1];
					a[j+1]=temp;
					
				}
			}
		}
		for(int num : a)
		{System.out.println(num+ " ");
	}

}
}
