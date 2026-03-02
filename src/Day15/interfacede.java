package Day15;
interface company
{
	void employee();
}

class emp implements company{
	public void employee()
	{
		System.out.println("The emp name is Madhura");
	}
}

class emp2 implements company{
	public void employee()
	{
		System.out.println("The emp name is Amit");
	}
}
public class interfacede {

	public static void main(String[] args) {
		emp e=new emp();
		emp2 e2=new emp2();
		e.employee();
		e2.employee();
		

	}

}
