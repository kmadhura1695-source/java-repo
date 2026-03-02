package Day15;

abstract class Animal{
	abstract void sound();
	abstract void food();

}
class dog extends Animal{
	void sound()
	{
		System.out.println("The dog barks");
		
	}
	void food()
	{
		System.out.println("The dog eats biscuits");
	}
}
class cow extends Animal{
	void sound()
	{
		System.out.println("The cow moos");
	}
	void food()
	{
		System.out.println("The cow eats grass");
	}
	
}
class cat extends Animal{
	void sound()
	{
		System.out.println("The cat meows");
	}
	void food()
	{
		System.out.println("The cat drinks milk");
	}
}
public class AnimalAbstract {

	public static void main(String[] args) {
   dog d=new dog();
   d.sound();
   d.food();
   cow c=new cow();
   c.sound();
   c.food();
   cat c1=new cat();
   c1.sound();
   c1.food();
   
   
    


	}

}
