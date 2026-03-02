package day18;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;

public class ListDemo {

	public static void main(String[] args) {
		List l= new ArrayList();
		l.add(10);
		l.add(96);
		l.add(100);
		l.add(33);
		l.add(10);
		l.add(96);
		l.add(100);
		l.add(33);
		l.add(null);
		
		System.out.println(l);
		/*for(int i=0;i<l.size();i++)
		{
			System.out.println(l.get(i));
		}*/
		
		Iterator itr=l.iterator(); 
		while(itr.hasNext())
		{
			System.out.println(itr.next());
		
		}
		System.out.println("================ListIterator============");
	    
		/*ListIterator litr=l.listIterator(); 
		while(litr.hasNext())
		{
			System.out.println(litr.next());
		}*/
		//to print in reverse order
		ListIterator litr=l.listIterator(8); 
		while(litr.hasPrevious())
		{
			System.out.println(litr.previous());
		}
	}

}
