package EnumDemo;

public class EnumDemo {

	public static void main(String[] args) {
		STATUS obj = STATUS.INPROGRESS;
		System.out.println(obj);//string name
		System.out.println(obj.ordinal());//index
		System.out.println(obj.getVal());//custom value 

	}

}
