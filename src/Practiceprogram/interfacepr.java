package Practiceprogram;

interface Animal
{
	void bark();
	void eat();
}

class dog implements Animal
{
	public void swim()
	{
		System.out.println("the dog is swiming ");
	}
	public void bark()
	{
		System.out.println("The dog is barking");
	}
	public void eat()
	{
		System.out.println("The dog is eating");
	}
}
public class interfacepr {
	
	

	public static void main(String[] args) {

dog d=new dog();
d.bark();
d.eat();

	}

}
