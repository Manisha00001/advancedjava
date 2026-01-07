package advancedjava;

public class CallByValueandReference {
	void meth(int num,int []arr) {
		num=10;
		arr[0]=10;
		return;
	}
	public static void main(String[] args) {//driver code
		CallByValueandReference ob=new CallByValueandReference();
		int arr[]=new int[1];
		int num=5;
		arr[0]=5;
		System.out.println(num);
		System.out.println(arr[0]);
		ob.meth(num, arr);
		System.out.println(num);
		System.out.println(arr[0]);
		
	}

}
