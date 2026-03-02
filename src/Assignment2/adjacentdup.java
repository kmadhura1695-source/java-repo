package Assignment2;

public class adjacentdup {

	public static  String removeDups(String str)
	{
	{
		int i=0;
		while(i<str.length()-1)
		{
			if(str.charAt(i)==str.charAt(i+1))
			{
				String newStr=str.substring(0,i)+ str.substring(i+2);
				return removeDups(newStr);
			}
			i++;
			
			}
		return str;
	}
		}

public static void main(String [] args) {
	String a="CallingJava";
	String result=removeDups(a);
    System.out.println("Output is :" +result);
}
	}


	