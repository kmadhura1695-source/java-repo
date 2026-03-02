package Assignment3;

public class ArraySumAverage {

	public static void main(String[] args) {
		int [] a= {10,20,30,40,50};
		int length= a.length;
		int sum=0;
		for(int i=0;i<length;i++)
			sum=sum+a[i];
		{
			System.out.println("The sum of the array elements: " +sum);
			float average=(float)sum/length;
			System.out.println("Average of the array elements: " +average);
		}
				}

}