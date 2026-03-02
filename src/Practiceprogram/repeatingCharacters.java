package Practiceprogram;
public class repeatingCharacters

{
	

/*interface emp
{
	void sal();
	

}

 class salary implements emp

{
	 public void sal() 
	
	{
	double sal = 0;
	System.out.println("The emp sal is :" +sal);
}


class repeatingCharacters {

}
*/
	public static void main(String[] args) {
		
		
		
	
 
 
		String s="pipeline";
		char[] ch=s.toCharArray();
		
		
		
		for(int i=0;i<ch.length;i++)
		{
			for(int j=1+i;j<ch.length;j++)
				if(ch[i]==ch[j])
				{
					System.out.println("The repeating char are:"+ch[j]);
				}
		}
	}}



	