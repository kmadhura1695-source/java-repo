package day7;

import java.util.Scanner;

public class ScannerDemo {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter your name ");
		String name= sc.nextLine();
		System.out.println("My name is:"+name);
		
		System.out.println("Enter your age");
		int age=sc.nextInt();
		System.out.println("Your age is: "+age);
		
		System.out.println("Enter Byte value");
		byte b=sc.nextByte();
		System.out.println("Your byte value is :"+b);
		
		System.out.println("Enter short value");
		short sh=sc.nextShort();
		System.out.println("Your short value is :"+sh);
		
		System.out.println("Enter phone number");
		long l=sc.nextLong();
		System.out.println("Your phone number is :"+l);
		
		System.out.println("Enter your height ");
		float f=sc.nextFloat();
		System.out.println("Your height is :"+f);
		
		System.out.println("I am having lunch");
		boolean B=sc.nextBoolean();
		System.out.println("I am having lunch :"+B);
		
		System.out.println("Enter your weight");
		double d=sc.nextDouble();
		System.out.println("Your weight is :"+d);
	}

}
