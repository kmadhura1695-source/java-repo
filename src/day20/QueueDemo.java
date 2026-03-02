package day20;

import java.util.PriorityQueue;
import java.util.Queue;

public class QueueDemo {

	public static void main(String[] args) {
		Queue q=new PriorityQueue();
		q.offer(10);
		q.offer(20);
		q.add(30);
		q.add(40);
		System.out.println(q);
		System.out.println(q.peek());
		q.poll();
		System.out.println(q);
		q.poll();
		System.out.println(q);	
	}
	

}
