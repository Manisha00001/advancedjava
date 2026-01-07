package advancedjava;

abstract class Hotel{
	abstract void sambar();
	void dosa() {
		System.out.println("cooked in front of all");
	}
}
abstract class Kitchen extends Hotel{
	abstract void powder();
	void sambar()
	{
		System.out.println("Cooking sambar in kitchen with secret powder");
	}
}
class Home extends Kitchen{
	
	void powder(){
		System.out.println("secret powder maked in home");
	}
}


public class AbstractionM {
	public static void main(String[] args) {
		Hotel h=new Home();
		h.dosa();
		
	}

}
