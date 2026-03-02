
package Assignment2;


		import java.util.Scanner;

		public class Non_rep_char {

		    public static void main(String[] args) {
		        
/*		        Scanner sc=new Scanner(System.in);
		        String s1;
		        System.out.println("Enter string");
		        s1=sc.nextLine();
		        for(char i: s1.toCharArray())
		        {
		            if(s1.indexOf(i) ==s1.lastIndexOf(i))
		            {
		                System.out.println("First non repeating character " +i);
		                break;
		            }
		        }
		        sc.close();

		    }

		
	}*/


Scanner sc=new Scanner(System.in);
String s1;
System.out.println("Enter the string");
s1=sc.nextLine();
for(char i:s1.toCharArray())
{
	if(s1.indexOf(i)==s1.lastIndexOf(i))
	{
		System.out.println("First non repeating char :"+i);
		break;
	}
	sc.close();
}
		    }
		}
		
		
		

		
	/*	Scanner sc=new Scanner(System.in);
		String s1;
		System.out.println("Enter the String");
		
		s1=sc.nextLine();
		for(char i:s1.toCharArray())
		{
			if(s1.indexOf)
		}*/