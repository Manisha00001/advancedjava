package advancedjava;

public class MultipleInheritance {
	interface Family{

		static void fam() {

			System.out.println("Happy family");

		}

	}

	interface Mom extends Family{

		void chutney();

	}

	interface Wife extends Family{

		void chutney();

	}

	class Husband implements Mom,Wife{

		public void chutney() {

			System.out.println("chutney cooked by husband");

		}

	}

	public class Test {

		public static void main(String[] args) {

			MultipleInheritance obj=new MultipleInheritance();
			MultipleInheritance.Husband  h= obj.new Husband();

			h.chutney();

		}

	}

}
