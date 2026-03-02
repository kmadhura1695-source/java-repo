package day20;

import java.util.ArrayDeque;

public class ArrayDequedemo {

	public static void main(String[] args) {
		ArrayDeque ad=new ArrayDeque();
		ad.add(60);
		ad.add(69);
		ad.offer(72);
		ad.offer(33);
		System.out.println(ad);
		ad.offerFirst(75);
		ad.offerLast(82);
		System.out.println(ad);
		ad.removeFirst();
		System.out.println(ad);
		ad.removeLast();
		System.out.println(ad);
	}

}
