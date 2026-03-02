package Practiceprogram;



public class smallestnumber {

	public static void main(String[] args) {
	int n1=10;
	int n2=51;
	int n3=2;
	int smallest;
	
	if(n1<=n2  &&  n1<=n3)
	{
		smallest=n1;
	}
	else
	{
		if(n2<=n1  && n2<=n3)
		{
			smallest=n2;
		}
		else
		smallest =n3;	
	}
	
	System.out.println("The smallest number is :"+smallest)	;
	}

}
