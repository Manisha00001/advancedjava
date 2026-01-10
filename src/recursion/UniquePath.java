package recursion;

public class UniquePath {
	
	    public static int check(int m, int n,int i,int j) {
	        if(i==m-1 && j==n-1){
	            return 1;
	        }
	        if(i>=m || j>=n){
	            return 0;
	        }
	        return check(m,n,i+1,j)+check(m,n,i,j+1);   
	    }
	    
public static void main(String[] args) {
	int m=3,n=7;
	System.out.println(check(m,n,0,0));
			
	}
}
