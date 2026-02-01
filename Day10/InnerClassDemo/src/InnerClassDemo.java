
public class InnerClassDemo {

	public static void main(String[] args) {
		A a= new A();
		
		A.B obj = new A.B();
		obj.print();
		System.out.println("-------------------------------------");

		
		A1 obja1= new A1();
		A1.B objb = obja1.new B();
		objb.print();

	}

}
