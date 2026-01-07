package advancedjava;

import java.util.Arrays;
import java.util.Scanner;

public class MinArr {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int arr[][]=new int[3][3];
		for(int i=0;i<arr.length;i++) {
			for(int j=0;j<arr.length;j++) {
				arr[i][j]=sc.nextInt();
				
			}
		}
		int row=arr.length,col=arr[0].length;
		for(int j=0;j<col;j++) {
			int min=arr[0][j];
			for(int i=1;i<row;i++) {
				if(arr[i][j]<min) {
					min=arr[i][j];
				}
			}
			System.out.println("min value in col:"+j+"="+min);
		}
		
	}

}
