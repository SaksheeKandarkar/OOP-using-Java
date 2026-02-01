package listdemo;
import java.util.*;

public class ArrayListPerson {
	public static void main(String[] args) {
		
		ArrayList<Person> par = new ArrayList<Person>();
		par.add(new Person());
		par.add(new Person(1,"Rutuja"));
		par.add(new Person(10,"Arjun"));
		
		par.add(1,new Person(10,"Kedar"));
		
		System.out.println(par);
		
	}

}
