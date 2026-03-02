package day9;

public class Arraydemo {

	public static void main(String[] args) {
		int[] a=new int[6];
		a[0]=10;
		a[1]=20;
		a[2]=30;
		a[3]=40;
		a[4]=50;
		a[5]=60;
		
		System.out.println(a.length);
		
		/*for(int i=0;i<a.length;i++)
		{
			System.out.print(a[i]+ " ");
			
			
		}*/
		
		for (int i:a)
		{
			System.out.println(i);
			
		}
		
		String[] b={"Madhu","Amit","Dhairya"};
		
		for (String x:b)
		{
			System.out.println(x);
			
			
		}
			
		
	}

}
