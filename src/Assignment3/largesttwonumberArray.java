package Assignment3;



		import java.util.Scanner;
		public class largesttwonumberArray {


		    public static void main(String[] args) {
		       
		        int i;
		        Scanner sc=new Scanner(System.in);
		        System.out.println("Enter the array size");
		        int n=sc.nextInt();
		        int a[] = new int[n];
		        System.out.println("Enter the array elements");
		        for(i=0;i<a.length;i++)
		        {
		            a[i]=sc.nextInt();

		        }
		        System.out.println("Array elements are");
		        for(i=0;i<a.length;i++)
		        {
		            System.out.print("  "+a[i]);

		        }
		        System.out.println(" ");
		        int large1, large2,temp;
		        large1=a[0];
		        large2=a[1];

		        if(large1<large2)
		        {
		            temp=large1;
		            large1=large2;
		            large2=temp;
		        }

		        for(i=2;i<a.length;i++)
		        {
		            if(a[i]>large1)
		            {
		                large2=large1;
		                large1=a[i];


		            }
		            else if(a[i]>large2 && a[i]!= large1)
		            {
		                large2=a[i];
		            }

		        }
		        System.out.println("First largest "+large1);
		        System.out.println("Second largest "+large2);
		        sc.close();

		    }

		

	}


