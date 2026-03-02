package Assignment2;

import java.util.Scanner;

public class Palindrome {

	public static void main(String[] args) {
		/*System.out.println("Enter Integer number");
		Scanner sc=new Scanner(System.in);
        int num=sc.nextInt();
        int rev=0,n, digit;
        n=num;
        while(num>0)
        {
            digit=num%10;
            rev=rev*10+digit;
            num=num/10;
        }
        if(n==rev)
        {
            System.out.println("Entered number is palindrome");
        }
        else
            System.out.println("Entered number is not palindrome");

    }*/
		System.out.println("Enter the number:");
		Scanner sc=new Scanner(System.in);
		int num=sc.nextInt();
		
		
		int rev=0,n,digit;
		n=num;
		
		while(num>0)
		{
			digit=num%10;
			rev=rev*10+digit;
			num=num/10;
		}
		if(n==rev)
		{ 
			System.out.println("Entered number is palindrome");
        }
        else
            System.out.println("Entered number is not palindrome");

    }
			
		
		}
		
		

	


