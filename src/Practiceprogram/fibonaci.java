package Practiceprogram;

public class fibonaci {

	public static void main(String[] args) {
		int n=10, firstterm=0, secondterm=1;
		System.out.println("the fibonacii serris till" +n+ "terms");
		
		for (int i=1;i<=10;i++)
		{
			System.out.print( firstterm+ " ,");
			int nextterm=firstterm+secondterm;
			firstterm=secondterm;
			secondterm=nextterm;
		}

	}

}
