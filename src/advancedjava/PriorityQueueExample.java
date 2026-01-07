package advancedjava;

import java.util.LinkedList;
import java.util.Queue;

public class PriorityQueueExample {
	public static void main(String[] args) {
		Queue<Integer> li=new LinkedList<>();
		li.offer(2);
		li.offer(6);//offer is used to add element and if memory full it won't through error
		li.add(5);//add is used to add element but if memory full it through error
		System.out.println(li.remove());
		System.out.println(li.peek());
	}

}
