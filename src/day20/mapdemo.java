package day20;

import java.util.HashMap;
import java.util.Map;

public class mapdemo {

	public static void main(String[] args) {
		Map m=new HashMap();
		m.put(101, 3000);
		m.put(102,4000);
		m.put(103, 5000);
		m.put(104, 6000);
		m.put(104, 8000);
		System.out.println(m);
		System.out.println(m.get(104));
		

	}

}
