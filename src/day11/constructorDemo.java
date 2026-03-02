package day11;

public class constructorDemo {
	public constructorDemo(int a, String b, boolean bl)
	{
		System.out.println("My age is : " +a+"-->" +b+"-->"+bl);
	}
String a;

	public static void main(String[] args) {
	constructorDemo cd=new constructorDemo(29,"Madhura", true);
	System.out.println(cd.a);
	constructorDemo cd1=new constructorDemo(30,"Amit", true);
	}

}
