package day19;

import java.util.Stack;

public class StackDemo {

	public static void main(String[] args) {
		Stack s=new Stack();
		s.add(10);
		s.add(20);
		s.add(30);
		s.push(40);
		s.add("Madhura");
		System.out.println(s);
		System.out.println(s.peek());//need to know which is to be removed first
		s.pop(); //to remove the value
		System.out.println(s);
		s.pop();
		System.out.println(s);
		s.pop();
		System.out.println(s);
		
	}

}
