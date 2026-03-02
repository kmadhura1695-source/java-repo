package day13;
class Dad
{
	Dad(int a)
	{
		System.out.println("dad cons");
	}
}

public class SuperCallingMethod extends Dad {

	SuperCallingMethod()
	{
		super(10);
		System.out.println("Child cons");
		
	}
	public static void main(String[] args) {
		SuperCallingMethod sd=new SuperCallingMethod();
		
	}

}
