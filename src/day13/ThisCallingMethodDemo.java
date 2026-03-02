package day13;

public class ThisCallingMethodDemo {
	
	ThisCallingMethodDemo()
	{
		System.out.println("cons 1");
	}
	ThisCallingMethodDemo(int a)
	{
		this();
		System.out.println("cons 2");//constructor overloading
	}
	ThisCallingMethodDemo(String a)
	{
		this(3);//if no value then constructor1 will be called as it has no agrs
		System.out.println("cons 3");
	}
	public static void main(String[] args) {
		ThisCallingMethodDemo td=new ThisCallingMethodDemo("Madhu");
		

	}

}
