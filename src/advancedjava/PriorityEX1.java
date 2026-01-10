package advancedjava;

import java.util.List;
import java.util.PriorityQueue;

public class PriorityEX1 {
	public static void main(String[] args) {
		PriorityQueue<Integer> pq=new PriorityQueue<>((a,b)->{
			if(a%2!=b%2) {
				return (a%2)-(b%2);
			}
			return a-b;
		});
		pq.addAll(List.of(5, 2, 7, 6,1, 4,3));
		while(!pq.isEmpty()) {
			System.out.println(pq.poll());
		}
	}

}
