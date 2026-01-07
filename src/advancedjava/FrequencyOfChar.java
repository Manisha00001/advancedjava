package advancedjava;

import java.util.HashMap;
import java.util.Scanner;

public class FrequencyOfChar {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		String str=sc.next();
		HashMap<Character,Integer> hm=new HashMap<>();
		for(char ch:str.toCharArray()) {
			if(hm.containsKey(ch)) {
				hm.put(ch, hm.get(ch)+1);
			}
			else {
				hm.put(ch, 1);
			}
		}
		System.out.println(hm);
		
	}

}
