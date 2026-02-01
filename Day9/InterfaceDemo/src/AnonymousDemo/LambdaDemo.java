package AnonymousDemo;

public class LambdaDemo {

	public static void main(String[] args) {
		AllMathOp add = (a,b)->a+b;
		System.out.println(add.performOp(10,3));
		
		AllMathOp sub = (a,b)->a-b;
		System.out.println(sub.performOp(10,3));
		
		AllMathOp mult = (a,b)->a*b;
		System.out.println(mult.performOp(10,3));
		
		
		

	}

}
