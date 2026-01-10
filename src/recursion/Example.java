package recursion;

public class Example {
	public static void main(String[] args) {
		/*String s="III";
		int sum=0;
        int I=5,V=5,X=10,L=50,C=100,D=500,M=1000;
        for(char ch:s.toCharArray()){
            sum+=ch;
        }
        System.out.println(sum);*/
		String s="malayalam";
		String op="";
		for(int i=s.length()-1;i>=0;i--) {
			op+=s.charAt(i);
		}
		System.out.println(op);
		if(s.equals(op)) {
			System.out.println("palindrome");
		}
		else {
			System.out.println("not");
		}
		
	}

}
