package revision;

public class minarray {

	public static void main(String[] args) {
		int[] a= {10,5,3,8};
		int min=a[0];
		
		for(int i=1;i<a.length;i++)
		{
			if(a[i]<min)
				min=a[i];
			
		}
		System.out.println("The minimum of array is:"+min);
	}
	
}
