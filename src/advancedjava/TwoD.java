package advancedjava;
import java.util.Arrays;
import java.util.Scanner;

public class TwoD {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int arr[][]=new int[3][3];
		int sum1=0;
		int sum2=0;
		for(int i=0;i<arr.length;i++) {
			for(int j=0;j<arr.length;j++) {
				arr[i][j]=sc.nextInt();
				if(i==j) {
					sum1+=arr[i][j];
				}
				if(j==arr.length-i-1) {
					sum2+=arr[i][j];
				}
			}
		}
		System.out.println(sum1);
		System.out.println(sum2);
		
		
	}

}
