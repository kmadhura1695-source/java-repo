package day10;

class Papa
{
	public void papamethod()
	{
		System.out.println("papa method");
	}
	
}
public class SingleInheritance  extends Papa{

	public static void main(String[] args) {
		Papa p=new Papa();
        p.papamethod();
        SingleInheritance sid=new SingleInheritance();
        sid.papamethod();
	}

}
