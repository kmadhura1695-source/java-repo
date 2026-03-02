package day13;

	class Pitashree
	{
	int a=30;	
	}
	
	public class SuperKeyworddemo extends Pitashree  {
	int a=20;
	
	public void display()
	{
		int a=10;
		System.out.println(a);
		System.out.println(this.a);
		System.out.println(super.a);
	}
	
	

	public static void main(String[] args) {
		
SuperKeyworddemo skd=new SuperKeyworddemo();
skd.display();

	}

}
