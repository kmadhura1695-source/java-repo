package Day6;

public class Animal {
	
	public void run()
	{
	System.out.println("I am running");
	}

	public  void bark()
	{
		System.out.println("I am barking");
	}
	public String name(String nm)
	{
		System.out.println("Dog name is: "+nm);
		return nm;
	}
	
	public int age(int ag)
	{
		System.out.println("Dog age is:"+ag);
		return ag;
	}
	public boolean action(boolean ac)
	{
		System.out.println("The dog is sleeping: "+ac);
		return ac;
		
	}
	public float height(float ht)
	{
		System.out.println("The height of the dog is:  "+ht);
		return ht;
		
	}
	
	public long phonenum(long ph)
	
	{
		System.out.println("The phone number is: "+ph);
		return ph;
	}
	
	public double weight(double wt)
	
	{
		System.out.println("The weight of the dog is :"+wt);
		return wt;
	}
	
	public static void main(String[] args) {
		Animal dog=new Animal();
		dog.run();
        dog.bark();
        dog.name("tom");
        dog.age(5);
        dog.name("shibu");
        dog.age(3);
        dog.action(true);
        dog.height(300);
        dog.phonenum(123456789);
        dog.weight(12);
        
        
	}

}
