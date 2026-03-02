package day18;

import java.util.ArrayList;
import java.util.Collection;

public class collectionvsarray {

	public static void main(String[] args) {
		int[] a= {10,20,30};
		collectionvsarray obj1=new collectionvsarray();
		collectionvsarray obj2=new collectionvsarray();
		collectionvsarray obj3=new collectionvsarray();
		
		collectionvsarray[] ca= {obj1,obj2,obj3};

	    Collection c=new ArrayList();
	    c.add(10);
	    c.add(20);
	    c.add("Jyoti");
	    c.add(12.23);
	    
	}

}
