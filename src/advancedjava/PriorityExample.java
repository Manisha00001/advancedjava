package advancedjava;

import java.util.HashMap;
import java.util.Map;
import java.util.PriorityQueue;

public class PriorityExample {
	public static void main(String[] args) {
		HashMap<Character,Integer> hm=new HashMap<>();
		hm.put('c', 99);
		hm.put('a', 97);
		PriorityQueue<Map.Entry<Character,Integer>> pq=new PriorityQueue<>((a,b)->{if(!a.getKey().equals(b.getKey())) {
			return b.getValue()-a.getValue();
		}
		return a.getKey()-b.getKey();});
		pq.addAll(hm.entrySet());
		String st="";
		while(!pq.isEmpty()) {
			Map.Entry<Character, Integer> res=pq.poll();
			st=st.concat(String.valueOf(res.getKey()).repeat(res.getValue()));
		}
		System.out.println(st);
	}

}
