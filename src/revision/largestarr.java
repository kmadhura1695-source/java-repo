package revision;

public class largestarr {

	public static void main(String[] args) {
		int [] b= {20,15,85,66,98,14};
		int largest=b[0];
		
		for(int i=1;i<b.length;i++)
		{
			if(b[i]>largest)
			{
				largest=b[i];
			}
			
		}System.out.println("The largest no is:"+largest);
				}

}
