package advancedjava;
import java.util.*;

public class BubbleSort {
	void sortB(int a[]) {
		boolean swap=true;
		while(swap) {
			swap=false;
			for(int i=0;i<a.length-1;i++) {
				if(a[i+1]<a[i]) {
					int temp=a[i];
					a[i]=a[i+1];
					a[i+1]=temp;
					swap=true;
				}	
			}
		}
		System.out.println(Arrays.toString(a));
	}
	public static void main(String[] args) {
		BubbleSort s=new BubbleSort();
		int a[]= {1,8,3,5,2,9};
		s.sortB(a);
		
	}
}
