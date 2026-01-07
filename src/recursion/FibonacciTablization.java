package recursion;

public class FibonacciTablization {
public static int fib(int n) {
	int[] dp=new int[n+1];
	//0 1 2 3 4 5
	//0 1 1 2 3 5
	dp[0]=0;
	dp[1]=1;
	for(int i=2;i<=n;i++) {
	  //dp[1]=dp[0]  + dp[1]
		dp[i]=dp[i-2]+dp[i-1];
	}
	return dp[n];
	
	}
public static void main(String[] args) {
	System.out.println("fib:"+fib(5));
	
	}

}
