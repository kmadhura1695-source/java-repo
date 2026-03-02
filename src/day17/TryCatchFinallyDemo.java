package day17;

import java.util.Scanner;
import java.util.TreeSet;

public class TryCatchFinallyDemo {

	public static void main(String[] args) {
		try 
		{
			System.out.println("1");
			System.out.println("2");
			//System.exit(0);
			System.out.println(10/0);
			System.out.println("3");
			TreeSet ts=new TreeSet();
			//ts.add(null);
			
			Scanner sc=new Scanner(System.in);
			sc.nextInt();
		}
      
		catch(ArithmeticException ae)
		{
    	  System.out.println("Catch Block1");
    	  //System.out.println(e);
    	  //e.printStackTrace();
    	 // System.out.println(e.getMessage());
    	  System.out.println(ae.toString());
		}
		catch(NullPointerException e)
		{
    	  System.out.println("Catch Block2");
    	  //System.out.println(e);
    	  //e.printStackTrace();
    	 // System.out.println(e.getMessage());
    	  System.out.println(e.toString());
		}
		catch(Exception e)
		{
    	  System.out.println("Catch Block3");
    	  //System.out.println(e);
    	  //e.printStackTrace();
    	 // System.out.println(e.getMessage());
    	  System.out.println(e.toString());
    	  
		}
		finally
		{
			try {
				int a=10/0;
			}
			catch(Exception e)
			{
				System.out.println("Nested catch");
				System.out.println(e);
				
			}
			finally
			{
				System.out.println("Nested Finally");
			}
			System.out.println("Finally block");
			
		}
	System.out.println("Last line of the Execution");
	
	}
	

}
