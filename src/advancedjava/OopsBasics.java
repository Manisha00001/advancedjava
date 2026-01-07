package advancedjava;

public class OopsBasics {
	String name;
	int roll;
	static String clg="VCET";
	OopsBasics(){
		System.out.println("constructor overload");
	}
	
	OopsBasics(String n,int r){
		name=n;
		roll=r;
		
	}
	void disp() {
		System.out.println(name+" "+roll+" "+clg);
	}
	public static void main(String[] args) {
		OopsBasics ob1=new OopsBasics("aa",1);
		OopsBasics ob2=new OopsBasics("bb",2);
		OopsBasics ob3=new OopsBasics("cc",3);
		OopsBasics ob4=new OopsBasics();
		ob1.disp();
		ob2.disp();
		ob3.disp();
		ob4.disp();
		
		
	}

}
