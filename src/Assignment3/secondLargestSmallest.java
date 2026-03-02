package Assignment3;

public class secondLargestSmallest {

	public static void main(String[] args) {
		int[] numbers = {11, 6, 3, 65,4,30};
		 int smallest = Integer.MAX_VALUE;
		 int secondSmallest = Integer.MAX_VALUE;
		 int largest = Integer.MIN_VALUE;
		 int secondLargest = Integer.MIN_VALUE;
		 for (int num : numbers) {
		 if (num < smallest) smallest = num;
		 if (num > largest) largest = num;
		 }
		 for (int num : numbers) {
		 if (num < secondSmallest && num != smallest) secondSmallest = num;
		 if (num > secondLargest && num != largest) secondLargest = num;
		 }
		 System.out.println("Smallest number: " + smallest);
		 System.out.println("Second Smallest number: " + secondSmallest);
		 System.out.println("Largest number: " + largest);
		 System.out.println("Second Largest number: " + secondLargest);
		 }
		

	}


