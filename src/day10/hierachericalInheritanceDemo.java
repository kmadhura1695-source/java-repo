package day10;

class Dad
{
	public void d()
	{
		System.out.println("Dad method");
		
	}
}

class Bro extends Dad
{
	public void b()
	{
		System.out.println("bro method");
	}
}

class Sis extends Dad
{
	public void s()
	{
		System.out.println("Sis method");
	}
}
public class hierachericalInheritanceDemo  extends Dad{
	public void me()
	{
		System.out.println("mine method");
	}

	public static void main(String[] args) {
		Dad d=new Dad();
		d.d();
		Sis s=new Sis();
		s.d();
		s.s();
		Bro b=new Bro();
		b.d();
		b.b();
		hierachericalInheritanceDemo hid=new hierachericalInheritanceDemo();
		hid.d();
		hid.me();
		
		
	}

}
