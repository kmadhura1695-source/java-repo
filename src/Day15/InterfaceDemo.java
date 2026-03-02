package Day15;

interface I1
{
	int a=10;
	void display();
}

public class InterfaceDemo implements I1{
	
	public void display()
	{
		System.out.println("My method");
	}

	public static void main(String[] args) {
		InterfaceDemo id=new InterfaceDemo();
		id.display();
		System.out.println(a);
	}

}
