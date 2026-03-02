package Practiceprogram;



interface animal
{
	void sound();
	void food();
	
}
class Dog implements animal
{
	 public void sound()
	{
		System.out.println("The dog barks");
	}
	 public void food()
	{
		System.out.println("The dog eats chapati");
	}
	
}
class Cat implements animal
{
	public void sound()
	{
		System.out.println("The cat meows");
	}
	public void food()
	{
		System.out.println("The cat drinks milk");
	}
}




public class Interfaceprogram {

	public static void main(String[] args) {
		Dog d1=new Dog();
		d1.sound();
		d1.food();
		Cat c1=new Cat();
		c1.sound();
		c1.food();

	}

}
