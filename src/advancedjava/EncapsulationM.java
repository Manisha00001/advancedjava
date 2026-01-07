
package advancedjava;

class Bean{
	private int num=10;
	public int getter() {
		return num;
	}
	public void setter(int n) {
		num=n;
	}
}
public class EncapsulationM {
	public static void main(String[] args) {
		Bean b=new Bean();
		b.setter(100);
		System.out.println(b.getter());
		
	}

}
