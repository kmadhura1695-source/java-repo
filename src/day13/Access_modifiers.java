package day13;

public class Access_modifiers {
	private void privateMethod()
	{
		System.out.println("private method");
		
	}
 void defaultMethod() //default method
 {
	 System.out.println("default method");
 }
 protected void protectedMethod()
 {
	 System.out.println("This is protected method");
 }
 public void publicMethod()
 {
	 System.out.println("This is public method");
 }
	public static void main(String[] args) {
		Access_modifiers am=new Access_modifiers();
		am.privateMethod();
		am.defaultMethod();
		am.protectedMethod();
		am.publicMethod();
	}

}

