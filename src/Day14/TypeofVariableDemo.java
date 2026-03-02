package Day14;

public class TypeofVariableDemo {
	public int glob=15;
	
	public void add()
	{
		int a=10;
		int b=20;
		System.out.println(a+b+glob);
	}

	public void sub()
	{
		int a=10;
		int b=20;
		System.out.println(a-b);
	}
	
	public static void main(String[] args) throws InterruptedException {
		
		TypeofVariableDemo td=new TypeofVariableDemo();
		td.add();
		Thread.sleep(5000); //time afterone excecution
		td.sub();
		
	}

}
