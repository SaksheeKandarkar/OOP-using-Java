package app;

import mypackage.Person;
import office.*;

public class AppDemo {

	public static void main(String[] args) {
		/*Person p = new Person();
		System.out.println("-------------------------");
		Emp e = new Emp();
		System.out.println("-------------------------");
		SalesManager sm= new SalesManager();
		*/
		
		Person p = new Person("Suresh",13,5,1991);
		System.out.println(p.display());
		System.out.println("-------------------------");
		
		Emp e = new Emp("Ramesh",6789.90f,22,4,1990);
		System.out.println(e.display());
		System.out.println("-------------------------");
		
		
		System.out.println("p instanceof Person :" +(p instanceof Person));
		
		System.out.println("p instanceof Emp :"+(p instanceof Emp));
		System.out.println("e instanceof Emp : "+(e instanceof Emp));
		System.out.println("e instanceof Person : "+(e instanceof Person));
		System.out.println("e instanceof Object: "+(e instanceof Object));
		System.out.println("p instanceof Object: " +(p instanceof Object));
		
	}

}
