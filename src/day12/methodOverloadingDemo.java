package day12;

public class methodOverloadingDemo {
	public void display(String b, int a)
	{
		System.out.println("method 1");
	}

	public void display(int a, String b)
	{
		System.out.println("method 2");
	}

	public static void main(String[] args) {
		
methodOverloadingDemo mo=new methodOverloadingDemo();
mo.display("madhura", 10);
mo.display(10,"amit");
	}

}
