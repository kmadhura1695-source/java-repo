package day13;

public class ThisKeywordDemo {
	
int a;

public void show(int a)
{
	this.a=a;
	System.out.println("Value of a:"+a);
	
}
	public static void main(String[] args) {
		ThisKeywordDemo tkd=new ThisKeywordDemo();
		System.out.println(tkd.a);
		tkd.show(10);
		System.out.println(tkd.a);
	}

}
