package recursion;

public class Example1 {
	public static int rec(int n) {
		System.out.println();
		if(n==10)
			return 10;
		else 
			return rec(n+1);
	}
	public static void main(String[] args) {
		rec(1);
		
	}

}
