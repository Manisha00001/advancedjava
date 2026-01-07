package advancedjava;
import java.util.*;

public class Panagram {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		String s1=sc.next();
		s1=s1.toLowerCase();
		boolean[] present=new boolean[26];
		for(int i=0;i<s1.length();i++) {
			char ch=s1.charAt(i);
			if(ch>='a'&&ch<='b') {
				present[ch-'a']=true;
			}
		}
		for(boolean value:present) {
			if(!value) {
				System.out.println("not a panagram");
				return;
			}
			else {
				System.out.println("panagram");
				return;
			}
		}
	}

}
