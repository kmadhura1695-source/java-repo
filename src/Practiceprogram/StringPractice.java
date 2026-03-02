package Practiceprogram;



public class StringPractice {
	public static void main(String[] args) {
		
		
String s="madhuratakte    ";
System.out.println(s);
String s1=new String("madhura");
String s2=new String("Amittakte");
String s3=new String("Dhairyasheel");
String s4=new String();//empty string
String s5=new String("Family");
int n=10;
char c1=s1.charAt(0);
System.out.println("The first character of string1 is :"+c1);
char chars1[]=s1.toCharArray();
char chars2[]=new char[5];
s1.getChars(0, 5, chars2, 0);
System.out.println("The first 5 chars of string1 is :"+new String(chars2));



System.out.println(s1);
System.out.println(s1.concat("Takte"));
System.out.println(s1.charAt(2));
System.out.println(s1.length());
System.out.println(s2.length());
System.out.println(s2.substring(5));
System.out.println(s2.substring(1,5));
System.out.println(s.contains(s1));
System.out.println(s1.equals(s4));
System.out.println(s1.equalsIgnoreCase(s4));
System.out.println(s1.isEmpty());
System.out.println(s4.isEmpty());
System.out.println(s2.replace("Amittakte","Madhu"));
System.out.println(s2);
//System.out.println(s2 []split(String 5 ));
//System.out.println(s3.intern());
System.out.println(s1.toUpperCase());
System.out.println(s3.toLowerCase());
//System.out.println(s2.toLowerCase(locale1)());
System.out.println(s.trim());

	}

}


	
