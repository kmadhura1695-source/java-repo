package Assignment1;

public class Calculator {

	public static void main(String[] args) {
	
		/*	double meter=8;
			double centimeter= meter*100;
			System.out.println("Length in centimeter is :"+centimeter+"cm");
	
*/
double num1=4;
double num2=2;
double result=0;
char operator='-';

switch(operator)
{
case '+':
result=num1+num2;
System.out.println(num1 + " + " + num2 + " = " + result);
break;

case '-':
result=num1-num2;
System.out.println(num1+"-"+num2+"=" +result);
break;

case '/':
	if(num2!=0)
	{
		result=num1/num2;
		System.out.println(num1+ "/" +num2+ "=" +result);
	}
		else
		{
			System.out.println("The division is not possible");
		}
		break;
		default:
			System.out.println("invalid operator");
	}

	
}
}

