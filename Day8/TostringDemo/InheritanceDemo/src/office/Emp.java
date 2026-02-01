package office;

import mypackage.Person;

public class Emp extends Person {
	private float salary;
	public Emp()
	{
	System.out.println("Emp Default constructor");
	}
	public Emp(String nm,float sal,int d, int m,int y)
	{
		super(nm,d,m,y);
		this.salary= sal;
	   System.out.println("Emp Parametried constructor");
	}
	
     @Override
	public String toString()
	{
		return super.toString()+" Salary "+ salary;
		
	}
	
	
	
}
