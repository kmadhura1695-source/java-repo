package Assignment2;

public class RemovecharString {

	public static void main(String[] args) {
		 /* String originalString = "madhura";
		    StringBuilder sb = new StringBuilder(originalString);
		    sb.deleteCharAt(3);// Remove 'v'
		    String newString = sb.toString();
		    System.out.println(newString); 
String n=sb.toString();
	}

}*/

		
		StringBuilder sb=new StringBuilder("Madhura");
		StringBuilder removed=sb.deleteCharAt(4);
		
		System.out.println(removed);
	}}
		