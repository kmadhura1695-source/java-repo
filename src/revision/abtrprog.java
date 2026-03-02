package revision;

abstract class basetests
{
	abstract void lauchbrowser();
	abstract void extecutetest();
	
}
abstract class login extends basetests
{
	void launchbrowser()
	{
		System.out.println("The browse is launching");
		
	}
	void executetest()
	{
		System.out.println("The test are executed");
		
	}
}
public class abtrprog {

	public static void main(String[] args) {
		
	}

}
