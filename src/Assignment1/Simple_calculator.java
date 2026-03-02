package Assignment1;

public class Simple_calculator {

	public static void main(String[] args) {
	

		 
		        double num1 = 10;
		        double num2 = 5;
		        char operator = '*'; 

		        double result=0;

		        switch (operator) {
		            case '+':
		                result = num1 + num2;
		                System.out.println(num1 + " + " + num2 + " = " + result);
		                break;
		            case '-':
		                result = num1 - num2;
		                System.out.println(num1 + " - " + num2 + " = " + result);
		                break;
		            case '*':
		                result = num1 * num2;
		                System.out.println(num1 + " * " + num2 + " = " + result);
		                break;
		            case '/':
		                if (num2 != 0) { 
		                    result = num1 / num2;
		                    System.out.println(num1 + " / " + num2 + " = " + result);
		                } else {
		                    System.out.println("Error: Division by zero is not allowed.");
		                }
		                break;
		            default:
		                System.out.println("Error: Invalid operator.");
		        }
		    }
		}
