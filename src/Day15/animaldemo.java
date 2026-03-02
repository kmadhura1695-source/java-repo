package Day15;
abstract class animal1{
	abstract void sound(); 
}

		
	class dog1 extends animal1{
		public void sound()
	{
		System.out.println("The dog is barking");
	}
		}
	class cat1 extends animal1{
		public void sound()
		
	{
		System.out.println("The cat does meow");
	}
}
public class animaldemo {

	public static void main(String[] args) {
		
dog1 d=new dog1();
cat1 c=new cat1();
d.sound();
c.sound();
	}

}
