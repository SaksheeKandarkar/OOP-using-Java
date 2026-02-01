package setdemo;
import java.util.*;

public class SetDemo {

	public static void main(String[] args) {
		//Set<String> setobj = new HashSet<String>();
		//[Suresh, Ovi, Yusuf, Atul, Ameya, Ramesh, Vidula]
		
		//Set<String> setobj = new LinkedHashSet<String>();
		//[Suresh, Ramesh, Ovi, Vidula, Ameya, Yusuf, Atul]
		
		Set<String> setobj = new TreeSet<String>();
		//[Ameya, Atul, Ovi, Ramesh, Suresh, Vidula, Yusuf]
		
		setobj.add("Suresh");	
		setobj.add("Ramesh");
		setobj.add("Ovi");
		setobj.add("Vidula");
		setobj.add("Ameya");
		setobj.add("Yusuf");
		setobj.add("Atul");
		
		//Duplicate elements 
		setobj.add("Ovi"); //will not generate error but will not get added into collection
		setobj.add("Vidula");
		
		System.out.println(setobj);
		
		System.out.println("\n Using Smart for loop");
		for(String s: setobj)
			System.out.println(s);
			
		System.out.println("\n Using Iterator ");
		Iterator<String> siter = setobj.iterator();
		while(siter.hasNext())
			System.out.println(siter.next());
		
		System.out.println(setobj.isEmpty());
		System.out.println(setobj.remove("Suresh"));
		System.out.println(setobj.contains("Suresh"));
		
			
			
		
	}

}
