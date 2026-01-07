package advancedjava;

import java.util.Scanner;

public class MagicArray {
	public static boolean magic(int arr[][]) {
		int d1=0,d2=0,r1=0,r2=0,r3=0,c1=0,c2=0,c3=0;
		for(int i=0;i<arr.length;i++) {
			d1+=arr[i][i];
			d2+=arr[i][arr.length-1-i];
		}
		return true;
	}
	public static void main(String[] args) {
		MagicArray ma=new MagicArray();
		Scanner sc=new Scanner(System.in);
		int arr[][]=new int[3][3];
		
		for(int i=0;i<arr.length;i++) {
			for(int j=0;j<arr.length;j++) {
				arr[i][j]=sc.nextInt();
			}
		}
		ma.magic(arr);
		
	}

}
