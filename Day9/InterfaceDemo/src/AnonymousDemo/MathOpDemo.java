package AnonymousDemo;

public class MathOpDemo {

	public static void main(String[] args) {
		MathOp obj = new MathOp() {
			public int add(int no1,int no2) {
				return no1+no2;
			}
			public int sub(int a,int b) {
				return a-b;
			}
		

	};
	
	System.out.println(obj.add(12,45));
	System.out.println(obj.sub(122,45));

}
}
