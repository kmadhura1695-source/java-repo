package Assignment1;

public class Largest_No {

	public static void main(String[] args) {
		int a=10;
		int b=50;
		int c=100;
		int Largest;
		if(a>=b && a>=c)
		{
			Largest =a;
		}
		else if(b>=a && b>=c)
		{
			Largest= b;
		}
		else
		{
			Largest=c;
		}
		System.out.println("The largest number is:"+ Largest);
	}
	
	

}
