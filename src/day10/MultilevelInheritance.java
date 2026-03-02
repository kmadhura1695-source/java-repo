package day10;

class Grandfather
{
	public void gf()
	{
		System.out.println("Grandfather method");
	}
}
class Father extends Grandfather
{
	public void f()
	{
		System.out.println("Father Method");
		
	}
}
public class MultilevelInheritance extends Father {
	
public void me()
{
	System.out.println("Mine Method");
}
	
	public static void main(String[] args) {
		Grandfather gf=new Grandfather();
		gf.gf();
		Father f=new Father();
		f.gf();
		f.f();
		
		
		MultilevelInheritance mil=new MultilevelInheritance();
       mil.gf();
       mil.f();
       mil.me();
       
	}

}
