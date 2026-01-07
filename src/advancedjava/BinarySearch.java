package advancedjava;

public class BinarySearch {
	public static void main(String[] args) {
		int []a= {1,2,3,4,5,6,7,8,9,10};
		int low=0;
		int high=a.length-1;
		int target=10;
		while(low<high) {
			int mid=(low+(high-low)/2);
			if(target==a[mid]) {
				System.out.println("target index:"+mid);
				return;
			}
			else if(target>a[mid]) {
				low=mid-1;
				
			}
			else {
				high=mid+1;
				
			}
		}
		System.out.println("not found");
	}

}
