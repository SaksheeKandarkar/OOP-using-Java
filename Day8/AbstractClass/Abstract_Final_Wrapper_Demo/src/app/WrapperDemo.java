package app;

public class WrapperDemo {

	public static void main(String[] args) {
		int a=15;
		Integer obji =a;//Boxing/Autoboxing
		System.out.println(a);
		System.out.println("boxing : "+ obji);
		
		Integer obj1= new Integer(a);
		System.out.println(obj1);
		
		int c = obj1;
		System.out.println("Unboxing : "+c); //unboxing
		
		
		String s="123";
		int res = Integer.parseInt(s);
		System.out.println(res);
		
		
		
	}

}
