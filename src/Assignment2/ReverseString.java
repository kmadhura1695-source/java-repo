package Assignment2;

public class ReverseString {

	public static void main(String[] args) {
		String s1="Madhura takte";
		
String s="Java program";
String rev="";
int length=s.length();

for(int i=length-1;i>=0;i--)
{
	rev=rev+s.charAt(i);
}
	System.out.println("The reversed string is :"+rev);
	}
}

