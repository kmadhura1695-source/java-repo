package day20;

import java.util.PriorityQueue;

public class PriorityQueueDemo {

	public static void main(String[] args) {
		PriorityQueue pq=new PriorityQueue();
        pq.offer(30);
        pq.offer(5);
        pq.add(98);
        pq.add(45);
        System.out.println(pq);
        System.out.println(pq.peek());
        pq.poll();
        System.out.println(pq);
        
	}

}
