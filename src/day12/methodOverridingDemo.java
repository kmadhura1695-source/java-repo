package day12;
class Parent
{
	public void show(int a)
	{
		System.out.println("parent Method");
	}
}

public class methodOverridingDemo extends Parent {

	public void show()
	{
		System.out.println("child Method");
	}
	
	public static void main(String[] args) {
		methodOverridingDemo mod=new methodOverridingDemo();
		mod.show();
		mod.show(10);
		Parent p=new methodOverridingDemo();
		p.show(1);// by using abstract
		
	}

}
