package advancedjava;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

public class TwoDArraylist {
	
	List<String> longestString(LinkedList<ArrayList<String>> li){
		ArrayList<String> res=new ArrayList<>();
		for(ArrayList<String> l:li) {
			System.out.println(l);
			int max=0;
			String op="";
			for(String s:l) {
				if(max<s.length()) {
					max=s.length();
					op=s;
					}	
			}
			res.add(op);
			
		}
		return res;
		
	}
	
	public static void main(String[] args) {
		LinkedList<ArrayList<String>> li=new LinkedList<>();
		
		li.add(new ArrayList<>());
		li.add(new ArrayList<>());
		li.add(new ArrayList<>());
		System.out.println(li.size());
		li.get(0).add("Manisha");
		li.get(0).add("golden");
		li.get(1).add("sunny");
		li.get(1).add("moon");
		li.get(2).add("danny");
		li.get(2).add("jennie");
		
		TwoDArraylist ob=new TwoDArraylist();
		System.out.println(ob.longestString(li));
		
		
	}

}
