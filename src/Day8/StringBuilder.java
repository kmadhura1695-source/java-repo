package Day8;

import java.util.Locale;

public class StringBuilder {

	public static void main(String[] args) {
		String s="Madhura";
		System.out.println(s);
		double num=123143.47;
		String s1=new String("madhura");
		System.out.println(s1);
		int age=30;
		System.out.println( s.concat("welcome"));
		System.out.println(s);
		System.out.println(s.length());
		System.out.println(s.charAt(3));
		System.out.println(s.contains(s1));
		System.out.println(s.equals(s1));
		System.out.println(s.equalsIgnoreCase(s1));
		System.out.println(s.format("My name is  %s and my age is %d:",s, age));
		System.out.println(s.format("Locale.GERMANY,%.2f",num));
		
		
	}
}

		