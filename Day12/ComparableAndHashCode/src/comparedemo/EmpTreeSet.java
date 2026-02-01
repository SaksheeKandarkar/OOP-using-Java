package comparedemo;

import java.util.*;

public class EmpTreeSet {

	public static void main(String[] args) {
		Scanner sc= new Scanner(System.in);
		String choice=sc.next();
		TreeSet<Emp> objE =null;
		switch(choice)
		{
		case "id":
			objE = new TreeSet<Emp>();
			break;
		case "name" :
			objE = new TreeSet<Emp>(new EmpNameComparison());
			break;
		case "salary":
			objE = new TreeSet<Emp>(new EmpSalaryComparator());
			break;
		default:
			objE = new TreeSet<Emp>();
			break;
		}
	
		
		objE.add(new Emp(23,"Radhika",4567));
		objE.add(new Emp(3,"B",5000));
		objE.add(new Emp(2,"C",3000));
		objE.add(new Emp(12,"A",90000));
		objE.add(new Emp(25,"Z",34000));
		//System.out.println(objE);
		for(Emp e:objE)
			System.out.println(e);
		
		System.out.println("-----------------------------");
			
		

	}

}
