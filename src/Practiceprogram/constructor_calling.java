package Practiceprogram;
class employee{
	String name;
	int emp_id;
	final String company_name="Tech for you";
	
	employee(String name, int emp_id)
	{
		this.name=name;
		this.emp_id=emp_id;
		
	}
}
class department extends employee{
	String department;
	
	department(String name , int emp_id, String department)
	{
		super(name,emp_id);
		this.department=department;
		
	}
	public void display()
	{
		System.out.println("The complany name is :"+company_name);
		System.out.println("The emp id is :"+emp_id);
		System.out.println("The emp name is :"+name);
		System.out.println("Thedepartment is: "+department);
		
	}
}

public class constructor_calling {

	public static void main(String[] args) {
		department p=new department("Amit",1456,"QA");
		p.display();
		System.out.println("_______________________________");
		department m=new department("Madhura",1563, "QA engineer");
		m.display();
		
		
		

	}

}
