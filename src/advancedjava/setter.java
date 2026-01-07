package advancedjava;

public class setter {

		String name;

		int roll;

		static String clg="VCET";

		setter(){

			System.out.println("Default Constructor");

		}

		setter(String name,int r){

			this();

			this.name=name;

			roll=r;

		}

		void disp(setter ob) {

			System.out.println(ob);

			System.out.println(this.name+" "+this.roll+" "+clg);

		}

		void meth() {

			System.out.println(this);

			this.disp(this);

		}




		public static void main(String[] args) {

			setter ob1=new setter("Kavin",44);

			setter ob2=new setter("Soniya",49);

			System.out.println(ob1);

			ob1.meth();

			System.out.println(ob2);

			ob2.meth();

		}

	}


