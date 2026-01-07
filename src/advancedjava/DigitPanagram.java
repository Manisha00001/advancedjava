package advancedjava;

import java.util.Scanner;

public class DigitPanagram {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		String s1=sc.next();
		s1=s1.toLowerCase();
		boolean[] present=new boolean[10];
		for(int i=0;i<s1.length();i++) {
			char ch=s1.charAt(i);
			if(ch>='0'&&ch<='9') {
				present[ch-'0']=true;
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
