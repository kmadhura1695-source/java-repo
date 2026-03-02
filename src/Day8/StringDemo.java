package Day8;

public class StringDemo {

	public static void main(String[] args) {
		String s1="java";//creating string by java
		char ch[]= {'s','t','r','i','n','g'};
		String s2=new String(ch);
		String s3=new String("Escort");
		String s4=new String("escort");
		System.out.println(s1);
		System.out.println(s2);
		System.out.println(s3);
		System.out.println(s1.concat("learning"));
	    System.out.println(s2.length());
	    System.out.println(s3.charAt(2));
	    System.out.println(s3.contains(s4));
	    System.out.println(s3.equals(s4));
	    System.out.println(s3.equalsIgnoreCase(s4));
	    System.out.println(s3.toLowerCase());
	    System.out.println(s3.toUpperCase());
	    
	}
	

}




