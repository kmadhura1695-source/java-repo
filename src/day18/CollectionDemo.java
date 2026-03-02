package day18;

import java.util.ArrayList;
import java.util.Collection;

public class CollectionDemo {

	public static void main(String[] args) {
		
		Collection c=new ArrayList();
		c.add(10);
		c.add(12.23);
		c.add("Madhura");
	    c.add(true);
	    System.out.println(c);
	    
	    Collection c1=new ArrayList();
	    c1.add(100);
	    c1.add(200);
	    c1.add(c);
	    c1.addAll(c);
	    c1.add(98.36);
	    System.out.println(c1);
	    System.out.println(c.contains(10));//to check if obj is added to c1
	    System.out.println(c1.containsAll(c));//checks if c1 contains all obj from c as a single obj which ever we are adding by addAll.
	    System.out.println(c1.isEmpty());//false because the c1 is not empty
	    //c1.remove(100);//to remove single obj
	    System.out.println(c1);
	    c1.remove(c);//to remove single obj
	    System.out.println(c1);
	    c1.removeAll(c);//it will all common ojb from and c1
	    System.out.println(c1);
	    System.out.println(c1.size());
	    c1.clear();//to remove everything
	    System.out.println(c1);
	    System.out.println(c1.isEmpty());
	    
	}

}
