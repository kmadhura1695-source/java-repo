package Assignment4;

public class Instance_variable {
	int empid=156;
	String emp_name="Madhura";
	long emp_salary=50000;
	String companyname="Vhs consulting";
	

	public static void main(String[] args) {
		Instance_variable Iv=new Instance_variable();
		System.out.println("The emp Id is :"+Iv.empid);
		System.out.println("The emplyee name is :"+Iv.emp_name);
		System.out.println("The employee salary is: "+Iv.emp_salary);
		System.out.println("The company name is :"+Iv.companyname);
		
	}

}
