package Assignment4;

public class Static_variable {
	   static String companyname="vhs consulting";
	   
	   String empName;
	   int empId;
	   long empSalary;
	   public void displayDetails() {
		   System.out.println("company name :"+companyname);
		   System.out.println("Employee name :"+empName);
		   System.out.println("Employee ID:"+empId);
		   System.out.println("employee Salary:" +empSalary);
		   
	   }

	public static void main(String[] args) {
		Static_variable emp1=new Static_variable();
		emp1.empName="Madhura";
		emp1.empId=156;
		emp1.empSalary=50000;
		
		Static_variable emp2=new Static_variable();
		emp2.empName="Gayatri";
		emp2.empId=132;
		emp2.empSalary=45000;
		
		emp1.displayDetails();
		emp2.displayDetails();
	
				

	}

}
