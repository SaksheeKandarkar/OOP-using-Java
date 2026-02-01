package hashingDemo;
import java.util.*;

public class HashSetDemo {

	public static void main(String[] args) {
		HashSet<Emp> hemp = new HashSet<Emp>();
		Emp e = new Emp(1,"A",2000,"Pune");
		hemp.add(e);
		hemp.add(new Emp(2,"B",5000,"Pune"));
		hemp.add(new Emp(5,"C",2500,"Satara"));
		hemp.add(new Emp(10,"D",1000,"Dhule"));
		hemp.add(new Emp(4,"E",7000,"Satara"));
		hemp.add(new Emp(15,"F",6000,"Dhule"));
		
		for(Emp e1: hemp)
			System.out.println(e1);
		
		
		//Contains method 1st compare HashCode and then Values
		
		System.out.println("-------------------------------------");
		boolean res=hemp.contains(new Emp(1,"A",2000,"Pune"));
		System.out.println(res);	
		
		
		System.out.println("-------------------------------------");
		
		boolean res1=hemp.contains(e);
		System.out.println(res1);	
		
	}

}
