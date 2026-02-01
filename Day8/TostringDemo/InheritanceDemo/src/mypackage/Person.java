package mypackage;

import utility.Date;

public class Person {
	private String name;
	private Date dob;
	public Person()
	{
		
		System.out.println("Persons default Constructor");
		this.dob=new Date();
	}
	
	public Person(String nm,int d,int m,int y)
	{
		
		System.out.println("Persons Parametrise Constructor");
		this.name=nm;
		this.dob = new Date(d,m,y);
	}
	
	/*
	public String display()
	{
		//return  "Name : "+ name+ "DOB: "+dob.toString();
		return  "Name : "+ name+ "DOB: "+dob;
		
	}
	*/
	public String toString()
	{
		//return  "Name : "+ name+ "DOB: "+dob.toString();
		return  "Name : "+ name+ "DOB: "+dob;
		
	}
	

}
