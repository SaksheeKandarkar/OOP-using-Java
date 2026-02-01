package operations;

public class MathDemo {

	public static void main(String[] args) {
		MathOp obj = new MathOp(12,4);
		System.out.println(obj.add());
		System.out.println(obj.subtract());
		System.out.println(obj.multiplication());
		System.out.println(obj.division());
		obj.MathAllOpOnSingleNo(45);

	}

}
