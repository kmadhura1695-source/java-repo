package day13;

class Papa
{
	public void show()
	{
		System.out.println("Parent Method");
	}
}

public class FinalKeywordDemo extends Papa{

	final int a=20;
	public void show()
	{
		System.out.println("Child Method");
	}
	
	public static void main(String[] args) {
		FinalKeywordDemo fd=new FinalKeywordDemo();
		System.out.println(fd.a);
	    fd.show();
	

	}

}
