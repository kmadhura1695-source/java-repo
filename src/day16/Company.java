package day16;
class Employee
{
	private int empID; //encapsulation
	private String name;
	private double salary;
	
	public void setEmpId(int eid)
	{
		empID=eid;
	}
    public int getEmpID()
    {
    	return empID;
    }

public void setName(String empname)
{
	name=empname;
}
public String getName()
{
	return name;
}
public void setSalary(double sal)
{
	salary=sal;
	
}
public double getSalary()
{
	return salary;
}
}
public class Company {

	public static void main(String[] args) {
		Employee e=new Employee();
		e.setEmpId(3000);
		e.setName("Madhura");
		e.setSalary(45000.00);
	
		System.out.println("Emp ID is :"+e.getEmpID());
		
		System.out.println("Emp name is :"+e.getName());
		
		System.out.println("Emp sal is :"+e.getSalary());
		

}
}