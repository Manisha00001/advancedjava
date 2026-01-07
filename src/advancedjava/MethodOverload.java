package advancedjava;

public class MethodOverload {
	String name;
	int roll;
	static String clg="VCET";
	MethodOverload(){
		System.out.println("no parameter method");
	}
	MethodOverload(float fl){
		System.out.println(fl);
	}
	
	MethodOverload(String n,int r){
		name=n;
		roll=r;
		
	}
	void disp() {
		System.out.println(name+" "+roll+" "+clg);
	}
	public static void main(String[] args) {
		MethodOverload ob1=new MethodOverload("aa",1);
		MethodOverload ob2=new MethodOverload();
		MethodOverload ob3=new MethodOverload(23.55f);
		ob1.disp();
		
		ob2.disp();
		
		
	}

}
