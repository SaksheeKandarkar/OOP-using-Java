package listdemo;

import java.util.ArrayList;

public class ArrayListDemo {

	public static void main(String[] args) {
		ArrayList ar = new ArrayList();
		ar.add(1);
		ar.add("Welcome");
		ar.add(45.6f);
		ar.add(new Person());
		ar.add("student");
		System.out.println(ar);
		
		for (Object o:ar)
		{
			if( o  instanceof String)
			System.out.println( ((String)o).toUpperCase());
		}
		

	}

}
class Student{

	@Override
	public String toString() {
		return "Student [Student class]";
	}
	
	
}
