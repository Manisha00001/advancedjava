package advancedjava;

import java.util.ArrayList;
import java.util.HashMap;

public class UniqueDigitCount {
	public static void main(String[] args) {
		int []freq=new int[10];
		int num=1015;
		while(num!=0){
			freq[num%10]++;
			num=num/10;
		}
		int count=0;
		for(int i:freq) {
			if(i!=0)count++;
		}
		System.out.println(count);
	}

}
