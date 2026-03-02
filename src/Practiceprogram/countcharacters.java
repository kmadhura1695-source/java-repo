package Practiceprogram;

import java.util.HashMap;
import java.util.Map;

public class countcharacters {

	public static void main(String[] args) {
      String myString="Banana";
      char charactertoCount='a';
      int occurences=counts(myString, charactertoCount);
      System.out.println("The number of char are:"+charactertoCount);
	}

	private static int counts(String myString, char charactertoCount) {
		// TODO Auto-generated method stub
		return 0;
	}

		/*String s="programing is fun";
		Map<Character,Integer> counts= new HashMap<>();
		
		for(char c:s.toCharArray())
		{
			counts.put(c, counts.getOrDefault(c,0) +1);
			
		}
System.out.println("Character counts:"+counts);
	}*/

}
