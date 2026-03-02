package day18;

import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

public class SetDemo {

	public static void main(String[] args) {
		Set s=new HashSet();
		s.add(10);
		s.add(96);
		s.add(100);
		s.add(33);
		s.add(10);//it doesnot allow duplicate data
		s.add(null);
		
		System.out.println(s);
      /* for(Object o: s)
       {
    	   System.out.println(o);
       }*/
		
		Iterator itr=s.iterator(); 
		while(itr.hasNext())
		{
			System.out.println(itr.next());
		}
		
	}

}

