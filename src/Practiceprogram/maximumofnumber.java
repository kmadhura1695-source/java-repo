package Practiceprogram;

import java.util.Scanner;

public class maximumofnumber {

	public static void main(String[] args) {
		
		 /*
		        int x, y, z;
		        Scanner s = new Scanner(System.in);
		        System.out.print("Enter the first number: ");
		        x = s.nextInt();
		        System.out.print("Enter the second number: ");
		        y = s.nextInt();
		        System.out.print("Enter the third number: ");
		        z = s.nextInt();
		        if ( x > y )
		        {
		            if ( x > z )
		            {
		                System.out.println("Largest number: " + x);
		            }
		            else
		            {
		                System.out.println("Largest number: " + z);
		            }
		        }
		        else
		        {
		            if ( y > z )
		            {
		                System.out.println("Largest number: " + y);
		            }
		            else 
		            {
		                System.out.println("Largest number: " + z);
		            }
		        }
		    
		}
}
*/
		
		
		
		int x, y, z;
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the first element:");
		x=sc.nextInt();
		System.out.println("Enter the 2nd element:");
		y=sc.nextInt();
		System.out.println("Enter the 3rd element:");
		z=sc.nextInt();
		if(x>y)
		{
			if(x>z)
			
			{
				System.out.println("The maximum element is:" +x);
			}
			else
			{
				System.out.println("The maximum is element is :" +z);
			}
		}
	if(y>z)
	{
		System.out.println("The maximum element is :"+y);
	}
	else
	{
		System.out.println("The maximum element is: "+z);
	}
	
		
	
			}
		}
		
