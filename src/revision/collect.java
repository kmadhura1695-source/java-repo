package revision;

import java.util.ArrayList;

public class collect {

	public static void main(String[] args) {
		ArrayList al=new ArrayList();
		al.add(100);
		al.add(200);
		al.add(300);
		System.out.println(al);
		System.out.println(al.size());
		al.remove(0);
		al.removeLast();
		al.clear();
		System.out.println(al);
		al.add("aa");
		al.add("bb");
		al.add("cc");
		System.out.println(al.contains("dd"));
		
		ArrayList al2=new ArrayList();
		al2.add("aa");
		al2.add("bb");
		al2.add("cc");
		System.out.println(al.containsAll(al2));
		System.out.println(al.isEmpty());
		System.out.println(al.size());
		System.out.println(al2);
	}

}
