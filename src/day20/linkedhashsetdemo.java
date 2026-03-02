package day20;

import java.util.LinkedHashSet;

public class linkedhashsetdemo {

	public static void main(String[] args) {
		LinkedHashSet lhs=new LinkedHashSet();
		lhs.add(59);
		lhs.add(87);
		lhs.add(28);
		lhs.add("madhu");
		lhs.add(null);
		lhs.add("madhu");
		lhs.add(null);
		System.out.println(lhs);
	}

}
