package Day15;
abstract class Vehicle
{
      abstract void start();
}
class Car extends Vehicle
{
	void start()
	{
		System.out.println("Car starts with keys");
	}
}
public class AbstractClassDemo extends Vehicle {
	void start()
	{
		System.out.println("Scooty starts with self/keys");
	}
	
	public static void main(String[] args) {
		Vehicle v=new Car();
		v.start();
		Car c=new Car();//another way
		c.start();
		Vehicle v1=new AbstractClassDemo();
		v1.start();
		AbstractClassDemo ab=new AbstractClassDemo();
		ab.start();
	}

}
